public class Main {
    public static void main(String[] args) {
        final int ROW_COUNT = 10;
        byte[][] bArr3;
        bArr3 = new byte[ROW_COUNT][];
        for (int i = 0; i < ROW_COUNT; i++) {
            bArr3[i] = new byte[i + 1];
            bArr3[i][0] = 1;
            bArr3[i][i] = 1;

            for (int j = 1; j < i; j++) {
                bArr3[i][j] = (byte) (bArr3[i - 1][j - 1] + bArr3[i - 1][j]);
            }
        }
        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < bArr3[i].length; j++)
            {
                System.out.print(bArr3[i][j]+" ");
            }
            System.out.println();

        }
    }
}
