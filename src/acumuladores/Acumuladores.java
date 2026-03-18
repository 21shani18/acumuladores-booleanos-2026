package acumuladores;

public class Acumuladores {

    // 1. Alguna fila tiene todos múltiplos de un número
    public boolean todosMultiplosEnAlgunaFila(int[][] mat, int num) {
        if (mat == null || mat.length == 0 || num <= 0) return false;

        boolean hayFila = false;
        for (int[] fila : mat) {
            boolean todos = true;
            for (int elem : fila) {
                todos = todos && (elem % num == 0);
            }
            hayFila = hayFila || todos;
        }
        return hayFila;
    }

    // 2. Cada fila de ambas matrices tiene al menos un elemento en común
    public boolean hayInterseccionPorFila(int[][] mat1, int[][] mat2) {
        if (mat1 == null || mat2 == null || mat1.length == 0 || mat2.length == 0) return false;
        if (mat1.length != mat2.length) return false;

        boolean todasCoinciden = true;
        for (int i = 0; i < mat1.length; i++) {
            boolean coincide = false;
            for (int x : mat1[i]) {
                for (int y : mat2[i]) {
                    coincide = coincide || (x == y);
                }
            }
            todasCoinciden = todasCoinciden && coincide;
        }
        return todasCoinciden;
    }

    // 3. Alguna fila suma más que la columna indicada
    public boolean algunaFilaSumaMasQueLaColumna(int[][] mat, int col) {
        if (mat == null || mat.length == 0 || col < 0 || col >= mat[0].length) return false;

        int sumaCol = 0;
        for (int i = 0; i < mat.length; i++) {
            sumaCol += mat[i][col];
        }

        boolean hayFilaMayor = false;
        for (int[] fila : mat) {
            int sumaFila = 0;
            for (int elem : fila) sumaFila += elem;
            hayFilaMayor = hayFilaMayor || (sumaFila > sumaCol);
        }
        return hayFilaMayor;
    }

    // 4. Cada columna de ambas matrices tiene al menos un elemento en común
    public boolean hayInterseccionPorColumna(int[][] mat1, int[][] mat2) {
        if (mat1 == null || mat2 == null || mat1.length == 0 || mat2.length == 0) return false;
        if (mat1[0].length != mat2[0].length) return false;

        boolean todasCoinciden = true;
        int cols = mat1[0].length;

        for (int j = 0; j < cols; j++) {
            boolean coincide = false;
            for (int i = 0; i < mat1.length; i++) {
                for (int k = 0; k < mat2.length; k++) {
                    coincide = coincide || (mat1[i][j] == mat2[k][j]);
                }
            }
            todasCoinciden = todasCoinciden && coincide;
        }
        return todasCoinciden;
    
}
}

