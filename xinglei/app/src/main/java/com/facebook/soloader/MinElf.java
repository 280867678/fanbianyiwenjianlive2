package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import kotlin.UByte;
import okhttp3.internal.ws.WebSocketProtocol;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* loaded from: classes6.dex */
public final class MinElf {
    public static final int DT_NEEDED = 1;
    public static final int DT_NULL = 0;
    public static final int DT_STRTAB = 5;
    public static final int ELF_MAGIC = 1179403647;
    public static final int PN_XNUM = 65535;
    public static final int PT_DYNAMIC = 2;
    public static final int PT_LOAD = 1;

    public static String[] extract_DT_NEEDED(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return extract_DT_NEEDED(fileInputStream.getChannel());
        } finally {
            fileInputStream.close();
        }
    }

    public static String[] extract_DT_NEEDED(FileChannel fileChannel) throws IOException {
        long j;
        long j2;
        int i;
        long j3;
        boolean z;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (getu32(fileChannel, allocate, 0L) == 1179403647) {
            boolean z2 = true;
            if (getu8(fileChannel, allocate, 4L) != 1) {
                z2 = false;
            }
            if (getu8(fileChannel, allocate, 5L) == 2) {
                allocate.order(ByteOrder.BIG_ENDIAN);
            }
            if (z2) {
                j = getu32(fileChannel, allocate, 28L);
            } else {
                j = get64(fileChannel, allocate, 32L);
            }
            if (z2) {
                j2 = getu16(fileChannel, allocate, 44L);
            } else {
                j2 = getu16(fileChannel, allocate, 56L);
            }
            if (z2) {
                i = getu16(fileChannel, allocate, 42L);
            } else {
                i = getu16(fileChannel, allocate, 54L);
            }
            if (j2 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                if (z2) {
                    j14 = getu32(fileChannel, allocate, 32L);
                } else {
                    j14 = get64(fileChannel, allocate, 40L);
                }
                if (z2) {
                    j2 = getu32(fileChannel, allocate, j14 + 28);
                } else {
                    j2 = getu32(fileChannel, allocate, j14 + 44);
                }
            }
            long j15 = j;
            long j16 = 0;
            while (true) {
                if (j16 >= j2) {
                    j3 = 0;
                    break;
                }
                if (z2) {
                    j13 = getu32(fileChannel, allocate, j15 + 0);
                } else {
                    j13 = getu32(fileChannel, allocate, j15 + 0);
                }
                if (j13 != 2) {
                    j15 += i;
                    j16++;
                } else if (z2) {
                    j3 = getu32(fileChannel, allocate, j15 + 4);
                } else {
                    j3 = get64(fileChannel, allocate, j15 + 8);
                }
            }
            long j17 = 0;
            if (j3 != 0) {
                long j18 = j3;
                long j19 = 0;
                int i2 = 0;
                while (true) {
                    if (z2) {
                        z = z2;
                        j4 = getu32(fileChannel, allocate, j18 + j17);
                    } else {
                        z = z2;
                        j4 = get64(fileChannel, allocate, j18 + j17);
                    }
                    if (j4 == 1) {
                        j5 = j3;
                        if (i2 != Integer.MAX_VALUE) {
                            i2++;
                        } else {
                            throw new ElfError("malformed DT_NEEDED section");
                        }
                    } else {
                        j5 = j3;
                        if (j4 == 5) {
                            if (z) {
                                j19 = getu32(fileChannel, allocate, j18 + 4);
                            } else {
                                j19 = get64(fileChannel, allocate, j18 + 8);
                            }
                        }
                    }
                    long j20 = 16;
                    j18 += z ? 8L : 16L;
                    j17 = 0;
                    if (j4 != 0) {
                        z2 = z;
                        j3 = j5;
                    } else if (j19 != 0) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= j2) {
                                j6 = 0;
                                break;
                            }
                            if (z) {
                                j9 = getu32(fileChannel, allocate, j + j17);
                            } else {
                                j9 = getu32(fileChannel, allocate, j + j17);
                            }
                            if (j9 == 1) {
                                if (z) {
                                    j10 = getu32(fileChannel, allocate, j + 8);
                                } else {
                                    j10 = get64(fileChannel, allocate, j + j20);
                                }
                                if (z) {
                                    j2 = j2;
                                    j11 = getu32(fileChannel, allocate, j + 20);
                                } else {
                                    j2 = j2;
                                    j11 = get64(fileChannel, allocate, j + 40);
                                }
                                if (j10 <= j19 && j19 < j11 + j10) {
                                    if (z) {
                                        j12 = getu32(fileChannel, allocate, j + 4);
                                    } else {
                                        j12 = get64(fileChannel, allocate, j + 8);
                                    }
                                    j6 = j12 + (j19 - j10);
                                }
                            } else {
                                j2 = j2;
                            }
                            j += i;
                            i3++;
                            j20 = 16;
                            j17 = 0;
                        }
                        long j21 = 0;
                        if (j6 != 0) {
                            String[] strArr = new String[i2];
                            int i4 = 0;
                            while (true) {
                                if (z) {
                                    j7 = getu32(fileChannel, allocate, j5 + j21);
                                } else {
                                    j7 = get64(fileChannel, allocate, j5 + j21);
                                }
                                if (j7 == 1) {
                                    if (z) {
                                        j8 = getu32(fileChannel, allocate, j5 + 4);
                                    } else {
                                        j8 = get64(fileChannel, allocate, j5 + 8);
                                    }
                                    strArr[i4] = getSz(fileChannel, allocate, j8 + j6);
                                    if (i4 != Integer.MAX_VALUE) {
                                        i4++;
                                    } else {
                                        throw new ElfError("malformed DT_NEEDED section");
                                    }
                                }
                                j5 += z ? 8L : 16L;
                                if (j7 != 0) {
                                    j21 = 0;
                                } else if (i4 == strArr.length) {
                                    return strArr;
                                } else {
                                    throw new ElfError("malformed DT_NEEDED section");
                                }
                            }
                        } else {
                            throw new ElfError("did not find file offset of DT_STRTAB table");
                        }
                    } else {
                        throw new ElfError("Dynamic section string-table not found");
                    }
                }
            } else {
                throw new ElfError("ELF file does not contain dynamic linking information");
            }
        } else {
            throw new ElfError("file is not ELF");
        }
    }

    private static String getSz(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            j = 1 + j;
            short u8Var = getu8(fileChannel, byteBuffer, j);
            if (u8Var == 0) {
                return sb.toString();
            }
            sb.append((char) u8Var);
        }
    }

    private static void read(FileChannel fileChannel, ByteBuffer byteBuffer, int i, long j) throws IOException {
        int read;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (read = fileChannel.read(byteBuffer, j)) != -1) {
            j += read;
        }
        if (byteBuffer.remaining() <= 0) {
            byteBuffer.position(0);
            return;
        }
        throw new ElfError("ELF file truncated");
    }

    private static long get64(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        read(fileChannel, byteBuffer, 8, j);
        return byteBuffer.getLong();
    }

    private static long getu32(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        read(fileChannel, byteBuffer, 4, j);
        return byteBuffer.getInt() & BodyPartID.bodyIdMax;
    }

    private static int getu16(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        read(fileChannel, byteBuffer, 2, j);
        return byteBuffer.getShort() & 65535;
    }

    private static short getu8(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        read(fileChannel, byteBuffer, 1, j);
        return (short) (byteBuffer.get() & UByte.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes6.dex */
    public static class ElfError extends RuntimeException {
        ElfError(String str) {
            super(str);
        }
    }
}
