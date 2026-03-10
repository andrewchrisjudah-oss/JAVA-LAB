package practice;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Practicee1<String> gpuStore = new Practicee1<>();

        System.out.print("Enter number of GPUs to add: ");
        int n = sc.nextInt();
        sc.nextLine();  

        for (int i = 0; i < n; i++) {
            System.out.print("Enter GPU " + (i + 1) + ": ");
            String gpuName = sc.nextLine();
            gpuStore.addGPU(gpuName);
        }

        
        System.out.println("\nGPUs Added:");
        gpuStore.showGPUs();

        System.out.print("\nEnter GPU to search: ");
        String search = sc.nextLine();

        if (gpuStore.searchGPU(search)) {
            System.out.println("Found GPU: " + search);
        } else {
            System.out.println("GPU not found: " + search);
        }

        sc.close();
    }
}
