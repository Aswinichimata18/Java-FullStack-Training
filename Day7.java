import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        CompletableFuture<Integer> order = CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching product price");
            return 500;
        })

        .thenApply(price -> {
            System.out.println("Adding GST");
            return price + (price * 5 / 100);
        })

        .thenApplyAsync(price -> {
            System.out.println("Applying discount");
            return price - 50;
        })

        .thenCompose(price -> CompletableFuture.supplyAsync(() -> {
            System.out.println("Adding delivery charges");
            return price + 40;
        }))

        .thenApply(price -> {
            System.out.println("Calculating final amount");
            return price;
        })

        .exceptionally(ex -> {
            System.out.println("Something went wrong");
            return 0;
        })

        .whenComplete((result, ex) -> {
            System.out.println("Order calculation completed");
        });

        order.thenAccept(total -> {
            System.out.println("Final Amount: " + total);
        })

        .thenRun(() -> {
            System.out.println("Order placed successfully");
        })

        .join();
    }
}

/*Expected output: 
Fetching product price
Adding GST
Applying discount
Adding delivery charges
Calculating final amount
Order calculation completed
Final Amount: 515
Order placed successfully */
