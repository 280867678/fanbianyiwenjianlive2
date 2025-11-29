package net.sqlcipher;

import java.util.ArrayList;

public class MatrixCursor extends AbstractCursor {
    private final int columnCount;
    private final String[] columnNames;
    private Object[] data;
    private int rowCount;

    public class RowBuilder {
        private final int endIndex;
        private int index;

        RowBuilder(int i, int i2) {
            this.index = i;
            this.endIndex = i2;
        }

        public RowBuilder add(Object obj) {
            if (this.index != this.endIndex) {
                Object[] access$000 = MatrixCursor.this.data;
                int i = this.index;
                this.index = i + 1;
                access$000[i] = obj;
                return this;
            }
            throw new CursorIndexOutOfBoundsException("No more columns left.");
        }
    }

    public MatrixCursor(String[] strArr, int i) {
        this.rowCount = 0;
        this.columnNames = strArr;
        this.columnCount = strArr.length;
        strArr = 1;
        if (i >= 1) {
            strArr = i;
        }
        this.data = new Object[(this.columnCount * strArr)];
    }

    public MatrixCursor(String[] strArr) {
        this(strArr, 16);
    }

    private Object get(int i) {
        if (i >= 0) {
            int i2 = this.columnCount;
            if (i < i2) {
                int i3 = this.mPos;
                if (i3 < 0) {
                    throw new CursorIndexOutOfBoundsException("Before first row.");
                } else if (i3 < this.rowCount) {
                    return this.data[(i3 * i2) + i];
                } else {
                    throw new CursorIndexOutOfBoundsException("After last row.");
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Requested column: ");
        stringBuilder.append(i);
        stringBuilder.append(", # of columns: ");
        stringBuilder.append(this.columnCount);
        throw new CursorIndexOutOfBoundsException(stringBuilder.toString());
    }

    public RowBuilder newRow() {
        this.rowCount++;
        int i = this.rowCount * this.columnCount;
        ensureCapacity(i);
        return new RowBuilder(i - this.columnCount, i);
    }

    public void addRow(Object[] objArr) {
        int length = objArr.length;
        int i = this.columnCount;
        if (length == i) {
            length = this.rowCount;
            this.rowCount = length + 1;
            length *= i;
            ensureCapacity(i + length);
            System.arraycopy(objArr, 0, this.data, length, this.columnCount);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("columnNames.length = ");
        stringBuilder.append(this.columnCount);
        stringBuilder.append(", columnValues.length = ");
        stringBuilder.append(objArr.length);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public void addRow(Iterable<?> iterable) {
        int i = this.rowCount;
        int i2 = this.columnCount;
        i *= i2;
        i2 += i;
        ensureCapacity(i2);
        if (iterable instanceof ArrayList) {
            addRow((ArrayList) iterable, i);
            return;
        }
        Object[] objArr = this.data;
        for (Object next : iterable) {
            if (i != i2) {
                int i3 = i + 1;
                objArr[i] = next;
                i = i3;
            } else {
                throw new IllegalArgumentException("columnValues.size() > columnNames.length");
            }
        }
        if (i == i2) {
            this.rowCount++;
            return;
        }
        throw new IllegalArgumentException("columnValues.size() < columnNames.length");
    }

    private void addRow(ArrayList<?> arrayList, int i) {
        int size = arrayList.size();
        if (size == this.columnCount) {
            this.rowCount++;
            Object[] objArr = this.data;
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i + i2] = arrayList.get(i2);
            }
            return;
        }
        i = new StringBuilder();
        i.append("columnNames.length = ");
        i.append(this.columnCount);
        i.append(", columnValues.size() = ");
        i.append(size);
        throw new IllegalArgumentException(i.toString());
    }

    private void ensureCapacity(int i) {
        Object obj = this.data;
        if (i > obj.length) {
            int length = obj.length * 2;
            if (length >= i) {
                i = length;
            }
            this.data = new Object[i];
            System.arraycopy(obj, 0, this.data, 0, obj.length);
        }
    }

    public int getCount() {
        return this.rowCount;
    }

    public String[] getColumnNames() {
        return this.columnNames;
    }

    public String getString(int i) {
        i = get(i);
        if (i == 0) {
            return 0;
        }
        return i.toString();
    }

    public short getShort(int i) {
        i = get(i);
        if (i == 0) {
            return (short) 0;
        }
        if (i instanceof Number) {
            return ((Number) i).shortValue();
        }
        return Short.parseShort(i.toString());
    }

    public int getInt(int i) {
        i = get(i);
        if (i == 0) {
            return 0;
        }
        if (i instanceof Number) {
            return ((Number) i).intValue();
        }
        return Integer.parseInt(i.toString());
    }

    public long getLong(int i) {
        i = get(i);
        if (i == 0) {
            return 0;
        }
        if (i instanceof Number) {
            return ((Number) i).longValue();
        }
        return Long.parseLong(i.toString());
    }

    public float getFloat(int i) {
        i = get(i);
        if (i == 0) {
            return 0;
        }
        if (i instanceof Number) {
            return ((Number) i).floatValue();
        }
        return Float.parseFloat(i.toString());
    }

    public double getDouble(int i) {
        i = get(i);
        if (i == 0) {
            return 0.0d;
        }
        if (i instanceof Number) {
            return ((Number) i).doubleValue();
        }
        return Double.parseDouble(i.toString());
    }

    public int getType(int i) {
        return DatabaseUtils.getTypeOfObject(get(i));
    }

    public boolean isNull(int i) {
        return get(i) == 0;
    }
}
