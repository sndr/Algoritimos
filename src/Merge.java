package src;

public class Merge {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int p1 = m - 1;          // Ponteiro para o último elemento válido de nums1
        int p2 = n - 1;          // Ponteiro para o último elemento de nums2
        int p = m + n - 1;       // Ponteiro para a última posição total de nums1
        // Enquanto houver elementos para comparar nos dois arrays
        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }
        // Se ainda sobrarem elementos em nums2, copia o restante
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }
}
