/*
    Colors:
        0 - white
        1 - yellow
        2 - red
        3 - green
        4 - blue
        5 - orange 
*/

public class Cubic {
    private final int[][][] cube = {
            { // white
                    { 0, 0, 0 },
                    { 0, 0, 0 },
                    { 0, 0, 0 }
            },
            { // orange
                    { 5, 5, 5 },
                    { 5, 5, 5 },
                    { 5, 5, 5 }
            },
            { // green
                    { 3, 3, 3 },
                    { 3, 3, 3 },
                    { 3, 3, 3 }
            },
            { // red
                    { 2, 2, 2 },
                    { 2, 2, 2 },
                    { 2, 2, 2 }
            },
            { // blue
                    { 4, 4, 4 },
                    { 4, 4, 4 },
                    { 4, 4, 4 }
            },
            { // yellow
                    { 1, 1, 1 },
                    { 1, 1, 1 },
                    { 1, 1, 1 }
            }
    };

    private static final char[] code_color = new char[] {
            'W', 'Y', 'R', 'G', 'B', 'O'
    };

    public static void throwError(String message) {
        throw new RuntimeException(message);
    }

    // Rotating ///////////////////////////////////////////////////////////////////
    /*
     * Rotate types:
     * R — Right: правая грань
     * L — Left: левая грань
     * U — Up: верхняя грань
     * D — Down: нижняя грань
     * F — Front: передняя грань
     * B — Back: задняя грань
     * M (Middle) — средний вертикальный слой между L и R; направление как у L
     * S (Standing) — средний слой между F и B; направление как у F
     * E (Equator) — средний горизонтальный слой между U и D; направление как у D
     */
    public void rotate(String rotateType, int times) {
        times %= 4;

        if (times == 0) {
            return;
        }

        int timesAbs = Math.abs(times);
        int sign = times / timesAbs;

        int rotates = Math.min(timesAbs, 4 - timesAbs);
        boolean rotate_clockwise = (sign == 1 && times != 3) || (sign != 1 && timesAbs == 3);

        switch (rotateType) {
            case "R": // works
                rotateRight(rotates, rotate_clockwise);
                break;
            case "L": // works
                rotateLeft(rotates, rotate_clockwise);
                break;
            case "U": 
                rotateUp(rotates, rotate_clockwise);
                break;
            case "D":
                rotateDown(rotates, rotate_clockwise);
                break;
            case "F":
                rotateFront(rotates, rotate_clockwise);
                break;
            case "B":
                rotateBack(rotates, rotate_clockwise);
                break;
            case "M":
                rotateMiddle(rotates, rotate_clockwise);
                break;
            case "S":
                rotateStanding(rotates, rotate_clockwise);
                break;
            case "E":
                rotateEquator(rotates, rotate_clockwise);
                break;
            default:
                throwError(
                        String.format("Unknown rotate type: \"%s\". Check rotate (Cubic.java) function!", rotateType));
        }
    }

    private void transpose(int[][] matrix) {
        for (int i = 0; i < 3; ++i) {
            for (int j = i; j < 3; ++j) {
                if (i != j)
                    matrix[i][j] = matrix[j][i];
            }
        }
    }

    private void rotRight90(int[][] matrix) {
        transpose(matrix);

        for (int i = 0; i < 3; ++i) {
            int temp = matrix[i][0];
            matrix[i][0] = matrix[i][2];
            matrix[i][2] = temp;
        }
    }

    private void rotLeft90(int[][] matrix) {
        transpose(matrix);

        for (int i = 0; i < 3; ++i) {
            int temp = matrix[0][i];
            matrix[0][i] = matrix[2][i];
            matrix[2][i] = temp;
        }
    }

    private void rot_(int[] sides, int rotates, int idx) {
        if (rotates == 1) {
            int lastSide = sides[3];
            int t1 = cube[lastSide][0][idx], t2 = cube[lastSide][1][idx], t3 = cube[lastSide][2][idx];

            for (int i = 3; i != 0; --i) {
                int s = sides[i], sLast = sides[i - 1];
                for (int j = 0; j < 3; ++j)
                    cube[s][j][idx] = cube[sLast][j][idx];
            }

            int s = sides[0];
            cube[s][0][idx] = t1;
            cube[s][1][idx] = t2;
            cube[s][2][idx] = t3;
        } else {
            for (int i = 0; i < 2; ++i) {
                int s = sides[i], sLast = sides[2 + i];
                int t1 = cube[s][0][idx], t2 = cube[s][1][idx], t3 = cube[s][2][idx];

                for (int j = 0; j < 3; ++j)
                    cube[s][j][idx] = cube[sLast][j][idx];

                cube[sLast][0][2] = t1;
                cube[sLast][1][2] = t2;
                cube[sLast][2][2] = t3;
            }
        }
    }

    private void rotateSide(int rotates, boolean rotate_clockwise, int sideIdx) {
        if (rotate_clockwise) {
            int[] sides = new int[] { 0, 4, 5, 2 };
            rot_(sides, rotates, sideIdx);
        } else {
            int[] sides = new int[] { 0, 2, 5, 4 };
            rot_(sides, rotates, sideIdx);
        }
    }

    private void rotateSideRight(int rotates, boolean rotate_clockwise) {
        rotateSide(rotates, rotate_clockwise, 2);
    }

    private void rotateSideLeft(int rotates, boolean rotate_clockwise) {
        rotateSide(rotates, rotate_clockwise, 0);
    }

    private void rotateRight(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {
            rotateSideRight(rotates, rotate_clockwise);
            if (rotates == 1) {
                rotRight90(cube[3]);
            } else {
                transpose(cube[3]);
            }
        } else {
            rotateSideRight(rotates, rotate_clockwise);

            if (rotates == 1) {
                rotLeft90(cube[3]);
            } else {
                transpose(cube[3]);
            }
        }
    }

    private void rotateEquator(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {

        } else {

        }
    }

    private void rotateStanding(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {

        } else {

        }
    }

    private void rotateMiddle(int rotates, boolean rotate_clockwise) {
        // not created yet
        
        if (rotate_clockwise) {
            rotateSideRight(rotates, rotate_clockwise);
            if (rotates == 1) {
                rotRight90(cube[3]);
            } else {
                transpose(cube[3]);
            }
        } else {
            rotateSideRight(rotates, rotate_clockwise);

            if (rotates == 1) {
                rotLeft90(cube[3]);
            } else {
                transpose(cube[3]);
            }
        }
    }

    private void rotateBack(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {

        } else {

        }
    }

    private void rotateFront(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {

        } else {

        }
    }

    private void rotateDown(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {

        } else {

        }
    }

    private void rotateUp(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {

        } else {

        }
    }

    private void rotateLeft(int rotates, boolean rotate_clockwise) {
        if (rotate_clockwise) {
            rotateSideLeft(rotates, rotate_clockwise);
            if (rotates == 1) {
                rotLeft90(cube[3]);
            } else {
                transpose(cube[3]);
            }
        } else {
            rotateSideLeft(rotates, rotate_clockwise);
            if (rotates == 1) {
                rotRight90(cube[3]);
            } else {
                transpose(cube[3]);
            }
        }
    }

    ////////////////////////////////////////////////////////////
    public String toString() {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < 3; ++i) {
            char[] line = new char[12];

            for (int j = 0; j < 3; ++j)
                line[j] = ' ';
            for (int j = 3; j < 6; ++j)
                line[j] = code_color[cube[0][i][j - 3]];
            for (int j = 6; j < 12; ++j)
                line[j] = ' ';

            str.append(new String(line));
            str.append("\n");
        }

        for (int i = 0; i < 3; ++i) {
            char[] line = new char[12];

            for (int j = 0; j < 12; ++j)
                line[j] = code_color[cube[j / 3 + 1][i][j % 3]];

            str.append(new String(line));
            str.append("\n");
        }

        for (int i = 0; i < 3; ++i) {
            char[] line = new char[12];

            for (int j = 0; j < 3; ++j)
                line[j] = ' ';
            for (int j = 3; j < 6; ++j)
                line[j] = code_color[cube[5][i][j - 3]];
            for (int j = 6; j < 12; ++j)
                line[j] = ' ';

            str.append(new String(line));
            str.append("\n");
        }

        return str.toString();
    }

    ////////////////////////////////////////////////////////////
    public Cubic(boolean shuffled) {
        if (shuffled) {
            IO.println("Not created yet");
        }
    }

    public Cubic() {
        this(false);
    }
}