public class Main {

    public static void selectionSort(int[] list) {

        for (int i = 0; i < list.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < list.length; j++) {
                if (list[j] < list[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = list[i];
            list[i] = list[minIndex];
            list[minIndex] = temp;
        }
    }

    public static void main(String[] args) {

        int[] numbers = new int[100000];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int)(Math.random() * 100000);
        }

        StopWatch watch = new StopWatch();

        watch.start();

        selectionSort(numbers);

        watch.stop();

        System.out.println("Execution time: " + watch.getElapsedTime() + " milliseconds");
    }
}