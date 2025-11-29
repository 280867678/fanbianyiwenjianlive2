package org.apache.commons.compress.archivers.zip;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

public class ExtraFieldUtils {
    private static final int WORD = 4;
    private static final Map<ZipShort, Class<?>> implementations = new ConcurrentHashMap();

    public static final class UnparseableExtraField {
        public static final UnparseableExtraField READ = new UnparseableExtraField(2);
        public static final int READ_KEY = 2;
        public static final UnparseableExtraField SKIP = new UnparseableExtraField(1);
        public static final int SKIP_KEY = 1;
        public static final UnparseableExtraField THROW = new UnparseableExtraField(0);
        public static final int THROW_KEY = 0;
        private final int key;

        private UnparseableExtraField(int i) {
            this.key = i;
        }

        public int getKey() {
            return this.key;
        }
    }

    static {
        register(AsiExtraField.class);
        register(X5455_ExtendedTimestamp.class);
        register(X7875_NewUnix.class);
        register(JarMarker.class);
        register(UnicodePathExtraField.class);
        register(UnicodeCommentExtraField.class);
        register(Zip64ExtendedInformationExtraField.class);
    }

    public static void register(java.lang.Class<?> r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r2.newInstance();	 Catch:{ ClassCastException -> 0x003e, InstantiationException -> 0x0027, IllegalAccessException -> 0x0010 }
        r0 = (org.apache.commons.compress.archivers.zip.ZipExtraField) r0;	 Catch:{ ClassCastException -> 0x003e, InstantiationException -> 0x0027, IllegalAccessException -> 0x0010 }
        r1 = implementations;	 Catch:{ ClassCastException -> 0x003e, InstantiationException -> 0x0027, IllegalAccessException -> 0x0010 }
        r0 = r0.getHeaderId();	 Catch:{ ClassCastException -> 0x003e, InstantiationException -> 0x0027, IllegalAccessException -> 0x0010 }
        r1.put(r0, r2);	 Catch:{ ClassCastException -> 0x003e, InstantiationException -> 0x0027, IllegalAccessException -> 0x0010 }
        return;
    L_0x0010:
        r0 = new java.lang.RuntimeException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r2);
        r2 = "'s no-arg constructor is not public";
        r1.append(r2);
        r2 = r1.toString();
        r0.<init>(r2);
        throw r0;
    L_0x0027:
        r0 = new java.lang.RuntimeException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r2);
        r2 = " is not a concrete class";
        r1.append(r2);
        r2 = r1.toString();
        r0.<init>(r2);
        throw r0;
    L_0x003e:
        r0 = new java.lang.RuntimeException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r2);
        r2 = " doesn't implement ZipExtraField";
        r1.append(r2);
        r2 = r1.toString();
        r0.<init>(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.register(java.lang.Class):void");
    }

    public static ZipExtraField createExtraField(ZipShort zipShort) throws InstantiationException, IllegalAccessException {
        Class cls = (Class) implementations.get(zipShort);
        if (cls != null) {
            return (ZipExtraField) cls.newInstance();
        }
        ZipExtraField unrecognizedExtraField = new UnrecognizedExtraField();
        unrecognizedExtraField.setHeaderId(zipShort);
        return unrecognizedExtraField;
    }

    public static ZipExtraField[] parse(byte[] bArr) throws ZipException {
        return parse(bArr, true, UnparseableExtraField.THROW);
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z) throws ZipException {
        return parse(bArr, z, UnparseableExtraField.THROW);
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z, UnparseableExtraField unparseableExtraField) throws ZipException {
        List arrayList = new ArrayList();
        int i = 0;
        while (i <= bArr.length - 4) {
            ZipShort zipShort = new ZipShort(bArr, i);
            int value = new ZipShort(bArr, i + 2).getValue();
            int i2 = i + 4;
            if (i2 + value > bArr.length) {
                int key = unparseableExtraField.getKey();
                if (key != 0) {
                    if (key != 1) {
                        if (key == 2) {
                            unparseableExtraField = new UnparseableExtraFieldData();
                            if (z) {
                                unparseableExtraField.parseFromLocalFileData(bArr, i, bArr.length - i);
                            } else {
                                unparseableExtraField.parseFromCentralDirectoryData(bArr, i, bArr.length - i);
                            }
                            arrayList.add(unparseableExtraField);
                        } else {
                            z = new StringBuilder();
                            z.append("unknown UnparseableExtraField key: ");
                            z.append(unparseableExtraField.getKey());
                            throw new ZipException(z.toString());
                        }
                    }
                    return (ZipExtraField[]) arrayList.toArray(new ZipExtraField[arrayList.size()]);
                }
                unparseableExtraField = new StringBuilder();
                unparseableExtraField.append("bad extra field starting at ");
                unparseableExtraField.append(i);
                unparseableExtraField.append(".  Block length of ");
                unparseableExtraField.append(value);
                unparseableExtraField.append(" bytes exceeds remaining");
                unparseableExtraField.append(" data of ");
                unparseableExtraField.append((bArr.length - i) - 4);
                unparseableExtraField.append(" bytes.");
                throw new ZipException(unparseableExtraField.toString());
            }
            try {
                ZipExtraField createExtraField = createExtraField(zipShort);
                if (z) {
                    createExtraField.parseFromLocalFileData(bArr, i2, value);
                } else {
                    createExtraField.parseFromCentralDirectoryData(bArr, i2, value);
                }
                arrayList.add(createExtraField);
                i += value + 4;
            } catch (byte[] bArr2) {
                throw ((ZipException) new ZipException(bArr2.getMessage()).initCause(bArr2));
            } catch (byte[] bArr22) {
                throw ((ZipException) new ZipException(bArr22.getMessage()).initCause(bArr22));
            }
        }
        return (ZipExtraField[]) arrayList.toArray(new ZipExtraField[arrayList.size()]);
    }

    public static byte[] mergeLocalFileDataData(ZipExtraField[] zipExtraFieldArr) {
        Object obj = (zipExtraFieldArr.length <= 0 || !(zipExtraFieldArr[zipExtraFieldArr.length - 1] instanceof UnparseableExtraFieldData)) ? null : 1;
        int length = zipExtraFieldArr.length;
        if (obj != null) {
            length--;
        }
        int i = length * 4;
        for (ZipExtraField localFileDataLength : zipExtraFieldArr) {
            i += localFileDataLength.getLocalFileDataLength().getValue();
        }
        Object obj2 = new byte[i];
        i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            System.arraycopy(zipExtraFieldArr[i2].getHeaderId().getBytes(), 0, obj2, i, 2);
            System.arraycopy(zipExtraFieldArr[i2].getLocalFileDataLength().getBytes(), 0, obj2, i + 2, 2);
            i += 4;
            Object localFileDataData = zipExtraFieldArr[i2].getLocalFileDataData();
            if (localFileDataData != null) {
                System.arraycopy(localFileDataData, 0, obj2, i, localFileDataData.length);
                i += localFileDataData.length;
            }
        }
        if (obj != null) {
            zipExtraFieldArr = zipExtraFieldArr[zipExtraFieldArr.length - 1].getLocalFileDataData();
            if (zipExtraFieldArr != null) {
                System.arraycopy(zipExtraFieldArr, 0, obj2, i, zipExtraFieldArr.length);
            }
        }
        return obj2;
    }

    public static byte[] mergeCentralDirectoryData(ZipExtraField[] zipExtraFieldArr) {
        Object obj = (zipExtraFieldArr.length <= 0 || !(zipExtraFieldArr[zipExtraFieldArr.length - 1] instanceof UnparseableExtraFieldData)) ? null : 1;
        int length = zipExtraFieldArr.length;
        if (obj != null) {
            length--;
        }
        int i = length * 4;
        for (ZipExtraField centralDirectoryLength : zipExtraFieldArr) {
            i += centralDirectoryLength.getCentralDirectoryLength().getValue();
        }
        Object obj2 = new byte[i];
        i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            System.arraycopy(zipExtraFieldArr[i2].getHeaderId().getBytes(), 0, obj2, i, 2);
            System.arraycopy(zipExtraFieldArr[i2].getCentralDirectoryLength().getBytes(), 0, obj2, i + 2, 2);
            i += 4;
            Object centralDirectoryData = zipExtraFieldArr[i2].getCentralDirectoryData();
            if (centralDirectoryData != null) {
                System.arraycopy(centralDirectoryData, 0, obj2, i, centralDirectoryData.length);
                i += centralDirectoryData.length;
            }
        }
        if (obj != null) {
            zipExtraFieldArr = zipExtraFieldArr[zipExtraFieldArr.length - 1].getCentralDirectoryData();
            if (zipExtraFieldArr != null) {
                System.arraycopy(zipExtraFieldArr, 0, obj2, i, zipExtraFieldArr.length);
            }
        }
        return obj2;
    }
}
