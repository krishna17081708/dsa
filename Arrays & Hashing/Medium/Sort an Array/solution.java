
class Solution {

    public int[] sortArray(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        qs(nums, low, high);
        return nums;
    }

    public void qs(int nums[], int low, int high) {
        if (low < high) {
            int pi = partition(nums, low, high);
            qs(nums, low, pi - 1);
            qs(nums, pi + 1, high);
        }
    }

    public int partition(int arr[], int low, int high) {

        // Randomized pivot selection
        int random = low + (int)(Math.random() * (high - low + 1));
        swap(arr, low, random);

        int pivot = arr[low];
        int i = low;
        int j = high;

        while (i < j) {

            while (i <= high - 1 && arr[i] <= pivot) {
                i++;
            }

            while (j >= low + 1 && arr[j] > pivot) {
                j--;
            }

            if (i < j) {
                swap(arr, i, j);
            }
        }

        swap(arr, low, j);
        return j;
    }

    public void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
