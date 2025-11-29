package com.googlecode.mp4parser.util;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;

public class Matrix {
    public static final Matrix ROTATE_0 = new Matrix(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_180 = new Matrix(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_270 = new Matrix(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_90 = new Matrix(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: a */
    double f1407a;

    /* renamed from: b */
    double f1408b;

    /* renamed from: c */
    double f1409c;

    /* renamed from: d */
    double f1410d;

    /* renamed from: tx */
    double f1411tx;

    /* renamed from: ty */
    double f1412ty;

    /* renamed from: u */
    double f1413u;

    /* renamed from: v */
    double f1414v;

    /* renamed from: w */
    double f1415w;

    public Matrix(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.f1413u = d5;
        this.f1414v = d6;
        this.f1415w = d7;
        this.f1407a = d;
        this.f1408b = d2;
        this.f1409c = d3;
        this.f1410d = d4;
        this.f1411tx = d8;
        this.f1412ty = d9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Matrix.class != obj.getClass()) {
            return false;
        }
        Matrix matrix = (Matrix) obj;
        return Double.compare(matrix.f1407a, this.f1407a) == 0 && Double.compare(matrix.f1408b, this.f1408b) == 0 && Double.compare(matrix.f1409c, this.f1409c) == 0 && Double.compare(matrix.f1410d, this.f1410d) == 0 && Double.compare(matrix.f1411tx, this.f1411tx) == 0 && Double.compare(matrix.f1412ty, this.f1412ty) == 0 && Double.compare(matrix.f1413u, this.f1413u) == 0 && Double.compare(matrix.f1414v, this.f1414v) == 0 && Double.compare(matrix.f1415w, this.f1415w) == 0;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f1413u);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f1414v);
        long doubleToLongBits3 = Double.doubleToLongBits(this.f1415w);
        long doubleToLongBits4 = Double.doubleToLongBits(this.f1407a);
        long doubleToLongBits5 = Double.doubleToLongBits(this.f1408b);
        long doubleToLongBits6 = Double.doubleToLongBits(this.f1409c);
        long doubleToLongBits7 = Double.doubleToLongBits(this.f1410d);
        long doubleToLongBits8 = Double.doubleToLongBits(this.f1411tx);
        long doubleToLongBits9 = Double.doubleToLongBits(this.f1412ty);
        return (((((((((((((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)))) * 31) + ((int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32)))) * 31) + ((int) (doubleToLongBits5 ^ (doubleToLongBits5 >>> 32)))) * 31) + ((int) (doubleToLongBits6 ^ (doubleToLongBits6 >>> 32)))) * 31) + ((int) (doubleToLongBits7 ^ (doubleToLongBits7 >>> 32)))) * 31) + ((int) (doubleToLongBits8 ^ (doubleToLongBits8 >>> 32)))) * 31) + ((int) (doubleToLongBits9 ^ (doubleToLongBits9 >>> 32)));
    }

    public String toString() {
        if (equals(ROTATE_0)) {
            return "Rotate 0°";
        }
        if (equals(ROTATE_90)) {
            return "Rotate 90°";
        }
        if (equals(ROTATE_180)) {
            return "Rotate 180°";
        }
        if (equals(ROTATE_270)) {
            return "Rotate 270°";
        }
        return "Matrix{u=" + this.f1413u + ", v=" + this.f1414v + ", w=" + this.f1415w + ", a=" + this.f1407a + ", b=" + this.f1408b + ", c=" + this.f1409c + ", d=" + this.f1410d + ", tx=" + this.f1411tx + ", ty=" + this.f1412ty + '}';
    }

    public static Matrix fromFileOrder(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        return new Matrix(d, d2, d4, d5, d3, d6, d9, d7, d8);
    }

    public static Matrix fromByteBuffer(ByteBuffer byteBuffer) {
        return fromFileOrder(IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer));
    }

    public void getContent(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1407a);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1408b);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f1413u);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1409c);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1410d);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f1414v);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1411tx);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1412ty);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f1415w);
    }
}
