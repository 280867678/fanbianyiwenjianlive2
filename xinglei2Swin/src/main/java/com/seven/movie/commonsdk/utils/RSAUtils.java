package com.seven.movie.commonsdk.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;

public class RSAUtils {
    private int keySize;

    public RSAUtils(int i) {
        this.keySize = i;
    }

    public BigInteger[] genKeys() throws Throwable {
        Random secureRandom = new SecureRandom();
        return genKeys(BigInteger.probablePrime((this.keySize / 2) - 1, secureRandom), BigInteger.probablePrime((this.keySize / 2) - 1, secureRandom), BigInteger.probablePrime(this.keySize / 2, secureRandom));
    }

    public BigInteger[] genKeys(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) throws Throwable {
        if (bigInteger3.compareTo(BigInteger.ONE) > 0) {
            BigInteger[] bigIntegerArr = new BigInteger[3];
            BigInteger multiply = bigInteger.multiply(bigInteger2);
            bigInteger = multiply.subtract(bigInteger).subtract(bigInteger2).add(BigInteger.ONE);
            if (bigInteger3.compareTo(bigInteger) >= null) {
                throw new Throwable("e must be smaller than (p-1)*(q-1)");
            } else if (bigInteger.gcd(bigInteger3).compareTo(BigInteger.ONE) == null) {
                bigInteger = bigInteger3.modInverse(bigInteger);
                bigIntegerArr[null] = bigInteger3;
                bigIntegerArr[1] = bigInteger;
                bigIntegerArr[2] = multiply;
                return bigIntegerArr;
            } else {
                throw new Throwable("e must be coprime with (p-1)*(q-1)");
            }
        }
        throw new Throwable("e must be larger than 1");
    }

    public byte[] encode(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws Throwable {
        byte[] bArr2 = bArr;
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            int i = this.keySize / 8;
            int i2 = i - 11;
            int i3 = 0;
            while (bArr2.length > i3) {
                int min = Math.min(bArr2.length - i3, i2);
                byte[] encodeBlock = encodeBlock(bArr, i3, min, bigInteger, bigInteger2, i);
                dataOutputStream.writeInt(encodeBlock.length);
                dataOutputStream.write(encodeBlock);
                i3 += min;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            dataOutputStream.close();
        }
        dataOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] encodeBlock(byte[] bArr, int i, int i2, BigInteger bigInteger, BigInteger bigInteger2, int i3) throws Throwable {
        try {
            if (!(bArr.length == i2 && i == 0)) {
                Object obj = new byte[i2];
                System.arraycopy(bArr, i, obj, 0, i2);
                bArr = obj;
            }
            i = new BigInteger(paddingBlock(bArr, i3));
            if (i.compareTo(bigInteger2) <= null) {
                return i.modPow(bigInteger, bigInteger2).toByteArray();
            }
            throw new Throwable("the message must be smaller than the modulue");
        } catch (byte[] bArr2) {
            bArr2.printStackTrace();
            return null;
        }
    }

    private byte[] paddingBlock(byte[] bArr, int i) throws Throwable {
        if (bArr.length <= i - 1) {
            try {
                Object obj = new byte[i];
                obj[0] = 1;
                int length = bArr.length;
                obj[1] = (byte) (length >> 24);
                obj[2] = (byte) (length >> 16);
                obj[3] = (byte) (length >> 8);
                obj[4] = (byte) length;
                System.arraycopy(bArr, 0, obj, i - length, length);
                return obj;
            } catch (byte[] bArr2) {
                bArr2.printStackTrace();
                return null;
            }
        }
        throw new Throwable("Message too large");
    }

    public byte[] decode(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws Throwable {
        bArr = new DataInputStream(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (bArr.available() > 0) {
            byte[] bArr2 = new byte[bArr.readInt()];
            bArr.readFully(bArr2);
            byteArrayOutputStream.write(decodeBlock(bArr2, bigInteger, bigInteger2));
        }
        bArr.close();
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] decodeBlock(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws Throwable {
        return recoveryPaddingBlock(new BigInteger(bArr).modPow(bigInteger, bigInteger2).toByteArray());
    }

    private byte[] recoveryPaddingBlock(byte[] bArr) throws Throwable {
        if (bArr[0] == (byte) 1) {
            int i = ((((bArr[1] & 255) << 24) + ((bArr[2] & 255) << 16)) + ((bArr[3] & 255) << 8)) + (bArr[4] & 255);
            Object obj = new byte[i];
            System.arraycopy(bArr, bArr.length - i, obj, 0, i);
            return obj;
        }
        throw new Throwable("Not RSA Block");
    }
}
