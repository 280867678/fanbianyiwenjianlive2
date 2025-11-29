package com.googlecode.mp4parser.util;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public class Matrix {

    /* renamed from: a */
    double f1228a;

    /* renamed from: b */
    double f1229b;

    /* renamed from: c */
    double f1230c;

    /* renamed from: d */
    double f1231d;

    /* renamed from: tx */
    double f1232tx;

    /* renamed from: ty */
    double f1233ty;

    /* renamed from: u */
    double f1234u;

    /* renamed from: v */
    double f1235v;

    /* renamed from: w */
    double f1236w;
    public static final Matrix ROTATE_0 = new Matrix(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_90 = new Matrix(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_180 = new Matrix(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_270 = new Matrix(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    public Matrix(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.f1234u = d5;
        this.f1235v = d6;
        this.f1236w = d7;
        this.f1228a = d;
        this.f1229b = d2;
        this.f1230c = d3;
        this.f1231d = d4;
        this.f1232tx = d8;
        this.f1233ty = d9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Matrix.class != obj.getClass()) {
            return false;
        }
        Matrix matrix = (Matrix) obj;
        return Double.compare(matrix.f1228a, this.f1228a) == 0 && Double.compare(matrix.f1229b, this.f1229b) == 0 && Double.compare(matrix.f1230c, this.f1230c) == 0 && Double.compare(matrix.f1231d, this.f1231d) == 0 && Double.compare(matrix.f1232tx, this.f1232tx) == 0 && Double.compare(matrix.f1233ty, this.f1233ty) == 0 && Double.compare(matrix.f1234u, this.f1234u) == 0 && Double.compare(matrix.f1235v, this.f1235v) == 0 && Double.compare(matrix.f1236w, this.f1236w) == 0;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f1234u);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f1235v);
        long doubleToLongBits3 = Double.doubleToLongBits(this.f1236w);
        long doubleToLongBits4 = Double.doubleToLongBits(this.f1228a);
        long doubleToLongBits5 = Double.doubleToLongBits(this.f1229b);
        long doubleToLongBits6 = Double.doubleToLongBits(this.f1230c);
        long doubleToLongBits7 = Double.doubleToLongBits(this.f1231d);
        long doubleToLongBits8 = Double.doubleToLongBits(this.f1232tx);
        long doubleToLongBits9 = Double.doubleToLongBits(this.f1233ty);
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
        return "Matrix{u=" + this.f1234u + ", v=" + this.f1235v + ", w=" + this.f1236w + ", a=" + this.f1228a + ", b=" + this.f1229b + ", c=" + this.f1230c + ", d=" + this.f1231d + ", tx=" + this.f1232tx + ", ty=" + this.f1233ty + '}';
    }

    public static Matrix fromFileOrder(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        return new Matrix(d, d2, d4, d5, d3, d6, d9, d7, d8);
    }

    public static Matrix fromByteBuffer(ByteBuffer byteBuffer) {
        return fromFileOrder(IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer));
    }

    public void getContent(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1228a);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1229b);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f1234u);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1230c);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1231d);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f1235v);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1232tx);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f1233ty);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f1236w);
    }
}
