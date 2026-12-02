package src;

public class SameTree {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Se ambos forem nulos, são iguais
        if (p == null && q == null) {
            return true;
        }

        // Se apenas um for nulo ou os valores forem diferentes, não são iguais
        if (p == null || q == null || p.val != q.val) {
            return false;
        }

        // Verifica recursivamente os galhos da esquerda e da direita
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
