package org.apache.commons.compress.archivers.tar;

import com.eclipsesource.v8.Platform;
import com.seven.movie.common.utils.IOUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public class TarArchiveEntry implements TarConstants, ArchiveEntry {
    public static final int DEFAULT_DIR_MODE = 16877;
    public static final int DEFAULT_FILE_MODE = 33188;
    public static final int MAX_NAMELEN = 31;
    public static final int MILLIS_PER_SECOND = 1000;
    private boolean checkSumOK;
    private int devMajor;
    private int devMinor;
    private final File file;
    private int groupId;
    private String groupName;
    private boolean isExtended;
    private byte linkFlag;
    private String linkName;
    private String magic;
    private long modTime;
    private int mode;
    private String name;
    private long realSize;
    private long size;
    private int userId;
    private String userName;
    private String version;

    private TarArchiveEntry() {
        String str = "";
        this.name = str;
        this.userId = 0;
        this.groupId = 0;
        this.size = 0;
        this.linkName = str;
        this.magic = "ustar\u0000";
        this.version = "00";
        this.groupName = str;
        this.devMajor = 0;
        this.devMinor = 0;
        str = System.getProperty("user.name", str);
        if (str.length() > 31) {
            str = str.substring(0, 31);
        }
        this.userName = str;
        this.file = null;
    }

    public TarArchiveEntry(String str) {
        this(str, false);
    }

    public TarArchiveEntry(String str, boolean z) {
        this();
        str = normalizeFileName(str, z);
        z = str.endsWith("/");
        this.name = str;
        this.mode = z ? DEFAULT_DIR_MODE : DEFAULT_FILE_MODE;
        this.linkFlag = z ? 53 : 48;
        this.modTime = new Date().getTime() / 1000;
        this.userName = "";
    }

    public TarArchiveEntry(String str, byte b) {
        this(str, b, false);
    }

    public TarArchiveEntry(String str, byte b, boolean z) {
        this(str, z);
        this.linkFlag = b;
        if (b == TarConstants.LF_GNUTYPE_LONGNAME) {
            this.magic = TarConstants.MAGIC_GNU;
            this.version = TarConstants.VERSION_GNU_SPACE;
        }
    }

    public TarArchiveEntry(File file) {
        this(file, normalizeFileName(file.getPath(), false));
    }

    public TarArchiveEntry(File file, String str) {
        String str2 = "";
        this.name = str2;
        this.userId = 0;
        this.groupId = 0;
        this.size = 0;
        this.linkName = str2;
        this.magic = "ustar\u0000";
        this.version = "00";
        this.groupName = str2;
        this.devMajor = 0;
        this.devMinor = 0;
        this.file = file;
        if (file.isDirectory()) {
            this.mode = DEFAULT_DIR_MODE;
            this.linkFlag = TarConstants.LF_DIR;
            int length = str.length();
            if (length != 0) {
                if (str.charAt(length - 1) == IOUtils.DIR_SEPARATOR_UNIX) {
                    this.name = str;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("/");
            this.name = stringBuilder.toString();
        } else {
            this.mode = DEFAULT_FILE_MODE;
            this.linkFlag = TarConstants.LF_NORMAL;
            this.size = file.length();
            this.name = str;
        }
        this.modTime = file.lastModified() / 1000;
        this.userName = str2;
    }

    public TarArchiveEntry(byte[] bArr) {
        this();
        parseTarHeader(bArr);
    }

    public TarArchiveEntry(byte[] bArr, ZipEncoding zipEncoding) throws IOException {
        this();
        parseTarHeader(bArr, zipEncoding);
    }

    public boolean equals(TarArchiveEntry tarArchiveEntry) {
        return getName().equals(tarArchiveEntry.getName());
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (TarArchiveEntry.class == obj.getClass()) {
                return equals((TarArchiveEntry) obj);
            }
        }
        return null;
    }

    public int hashCode() {
        return getName().hashCode();
    }

    public boolean isDescendent(TarArchiveEntry tarArchiveEntry) {
        return tarArchiveEntry.getName().startsWith(getName());
    }

    public String getName() {
        return this.name.toString();
    }

    public void setName(String str) {
        this.name = normalizeFileName(str, false);
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public String getLinkName() {
        return this.linkName.toString();
    }

    public void setLinkName(String str) {
        this.linkName = str;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public int getGroupId() {
        return this.groupId;
    }

    public void setGroupId(int i) {
        this.groupId = i;
    }

    public String getUserName() {
        return this.userName.toString();
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getGroupName() {
        return this.groupName.toString();
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setIds(int i, int i2) {
        setUserId(i);
        setGroupId(i2);
    }

    public void setNames(String str, String str2) {
        setUserName(str);
        setGroupName(str2);
    }

    public void setModTime(long j) {
        this.modTime = j / 1000;
    }

    public void setModTime(Date date) {
        this.modTime = date.getTime() / 1000;
    }

    public Date getModTime() {
        return new Date(this.modTime * 1000);
    }

    public Date getLastModifiedDate() {
        return getModTime();
    }

    public boolean isCheckSumOK() {
        return this.checkSumOK;
    }

    public File getFile() {
        return this.file;
    }

    public int getMode() {
        return this.mode;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        if (j >= 0) {
            this.size = j;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Size is out of range: ");
        stringBuilder.append(j);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int getDevMajor() {
        return this.devMajor;
    }

    public void setDevMajor(int i) {
        if (i >= 0) {
            this.devMajor = i;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Major device number is out of range: ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int getDevMinor() {
        return this.devMinor;
    }

    public void setDevMinor(int i) {
        if (i >= 0) {
            this.devMinor = i;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Minor device number is out of range: ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public boolean isExtended() {
        return this.isExtended;
    }

    public long getRealSize() {
        return this.realSize;
    }

    public boolean isGNUSparse() {
        return this.linkFlag == TarConstants.LF_GNUTYPE_SPARSE;
    }

    public boolean isGNULongLinkEntry() {
        return this.linkFlag == TarConstants.LF_GNUTYPE_LONGLINK && this.name.equals(TarConstants.GNU_LONGLINK);
    }

    public boolean isGNULongNameEntry() {
        return this.linkFlag == TarConstants.LF_GNUTYPE_LONGNAME && this.name.equals(TarConstants.GNU_LONGLINK);
    }

    public boolean isPaxHeader() {
        byte b = this.linkFlag;
        if (b != (byte) 120) {
            if (b != TarConstants.LF_PAX_EXTENDED_HEADER_UC) {
                return false;
            }
        }
        return true;
    }

    public boolean isGlobalPaxHeader() {
        return this.linkFlag == TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER;
    }

    public boolean isDirectory() {
        File file = this.file;
        if (file != null) {
            return file.isDirectory();
        }
        if (this.linkFlag == TarConstants.LF_DIR || getName().endsWith("/")) {
            return true;
        }
        return false;
    }

    public boolean isFile() {
        File file = this.file;
        if (file != null) {
            return file.isFile();
        }
        byte b = this.linkFlag;
        if (b != (byte) 0) {
            if (b != TarConstants.LF_NORMAL) {
                return getName().endsWith("/") ^ true;
            }
        }
        return true;
    }

    public boolean isSymbolicLink() {
        return this.linkFlag == (byte) 50;
    }

    public boolean isLink() {
        return this.linkFlag == (byte) 49;
    }

    public boolean isCharacterDevice() {
        return this.linkFlag == TarConstants.LF_CHR;
    }

    public boolean isBlockDevice() {
        return this.linkFlag == TarConstants.LF_BLK;
    }

    public boolean isFIFO() {
        return this.linkFlag == TarConstants.LF_FIFO;
    }

    public TarArchiveEntry[] getDirectoryEntries() {
        File file = this.file;
        int i = 0;
        if (file != null) {
            if (file.isDirectory()) {
                String[] list = this.file.list();
                TarArchiveEntry[] tarArchiveEntryArr = new TarArchiveEntry[list.length];
                while (i < list.length) {
                    tarArchiveEntryArr[i] = new TarArchiveEntry(new File(this.file, list[i]));
                    i++;
                }
                return tarArchiveEntryArr;
            }
        }
        return new TarArchiveEntry[0];
    }

    public void writeEntryHeader(byte[] r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = 0;
        r1 = org.apache.commons.compress.archivers.tar.TarUtils.DEFAULT_ENCODING;	 Catch:{ IOException -> 0x0007 }
        r2.writeEntryHeader(r3, r1, r0);	 Catch:{ IOException -> 0x0007 }
        goto L_0x000c;
    L_0x0007:
        r1 = org.apache.commons.compress.archivers.tar.TarUtils.FALLBACK_ENCODING;	 Catch:{ IOException -> 0x000d }
        r2.writeEntryHeader(r3, r1, r0);	 Catch:{ IOException -> 0x000d }
    L_0x000c:
        return;
    L_0x000d:
        r3 = move-exception;
        r0 = new java.lang.RuntimeException;
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.tar.TarArchiveEntry.writeEntryHeader(byte[]):void");
    }

    public void writeEntryHeader(byte[] bArr, ZipEncoding zipEncoding, boolean z) throws IOException {
        byte[] bArr2 = bArr;
        ZipEncoding zipEncoding2 = zipEncoding;
        long j = (long) this.mode;
        byte[] bArr3 = bArr;
        boolean z2 = z;
        int writeEntryHeaderField = writeEntryHeaderField(j, bArr3, TarUtils.formatNameBytes(this.name, bArr, 0, 100, zipEncoding2), 8, z2);
        writeEntryHeaderField = writeEntryHeaderField((long) this.userId, bArr3, writeEntryHeaderField, 8, z2);
        int writeEntryHeaderField2 = writeEntryHeaderField(this.modTime, bArr3, writeEntryHeaderField(this.size, bArr3, writeEntryHeaderField((long) this.groupId, bArr3, writeEntryHeaderField, 8, z2), 12, z2), 12, z2);
        int i = writeEntryHeaderField2;
        int i2 = 0;
        while (i2 < 8) {
            int i3 = i + 1;
            bArr2[i] = (byte) 32;
            i2++;
            i = i3;
        }
        i2 = i + 1;
        bArr2[i] = r7.linkFlag;
        j = (long) r7.devMajor;
        bArr3 = bArr;
        z2 = z;
        writeEntryHeaderField = writeEntryHeaderField(j, bArr3, TarUtils.formatNameBytes(r7.groupName, bArr, TarUtils.formatNameBytes(r7.userName, bArr, TarUtils.formatNameBytes(r7.version, bArr, TarUtils.formatNameBytes(r7.magic, bArr, TarUtils.formatNameBytes(r7.linkName, bArr, i2, 100, zipEncoding2), 6), 2), 32, zipEncoding2), 32, zipEncoding2), 8, z2);
        i2 = writeEntryHeaderField((long) r7.devMinor, bArr3, writeEntryHeaderField, 8, z2);
        while (i2 < bArr2.length) {
            i = i2 + 1;
            bArr2[i2] = (byte) 0;
            i2 = i;
        }
        TarUtils.formatCheckSumOctalBytes(TarUtils.computeCheckSum(bArr), bArr, writeEntryHeaderField2, 8);
    }

    private int writeEntryHeaderField(long j, byte[] bArr, int i, int i2, boolean z) {
        if (z || (j >= 0 && j < (1 << ((i2 - 1) * 3)))) {
            return TarUtils.formatLongOctalOrBinaryBytes(j, bArr, i, i2);
        }
        return TarUtils.formatLongOctalBytes(0, bArr, i, i2);
    }

    public void parseTarHeader(byte[] r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = org.apache.commons.compress.archivers.tar.TarUtils.DEFAULT_ENCODING;	 Catch:{ IOException -> 0x0006 }
        r2.parseTarHeader(r3, r0);	 Catch:{ IOException -> 0x0006 }
        goto L_0x000c;
    L_0x0006:
        r0 = org.apache.commons.compress.archivers.tar.TarUtils.DEFAULT_ENCODING;	 Catch:{ IOException -> 0x000d }
        r1 = 1;	 Catch:{ IOException -> 0x000d }
        r2.parseTarHeader(r3, r0, r1);	 Catch:{ IOException -> 0x000d }
    L_0x000c:
        return;
    L_0x000d:
        r3 = move-exception;
        r0 = new java.lang.RuntimeException;
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.tar.TarArchiveEntry.parseTarHeader(byte[]):void");
    }

    public void parseTarHeader(byte[] bArr, ZipEncoding zipEncoding) throws IOException {
        parseTarHeader(bArr, zipEncoding, false);
    }

    private void parseTarHeader(byte[] bArr, ZipEncoding zipEncoding, boolean z) throws IOException {
        this.name = z ? TarUtils.parseName(bArr, 0, 100) : TarUtils.parseName(bArr, 0, 100, zipEncoding);
        this.mode = (int) TarUtils.parseOctalOrBinary(bArr, 100, 8);
        this.userId = (int) TarUtils.parseOctalOrBinary(bArr, 108, 8);
        this.groupId = (int) TarUtils.parseOctalOrBinary(bArr, 116, 8);
        this.size = TarUtils.parseOctalOrBinary(bArr, 124, 12);
        this.modTime = TarUtils.parseOctalOrBinary(bArr, 136, 12);
        this.checkSumOK = TarUtils.verifyCheckSum(bArr);
        this.linkFlag = bArr[Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED];
        this.linkName = z ? TarUtils.parseName(bArr, 157, 100) : TarUtils.parseName(bArr, 157, 100, zipEncoding);
        this.magic = TarUtils.parseName(bArr, 257, 6);
        this.version = TarUtils.parseName(bArr, TarConstants.VERSION_OFFSET, 2);
        this.userName = z ? TarUtils.parseName(bArr, 265, 32) : TarUtils.parseName(bArr, 265, 32, zipEncoding);
        this.groupName = z ? TarUtils.parseName(bArr, 297, 32) : TarUtils.parseName(bArr, 297, 32, zipEncoding);
        this.devMajor = (int) TarUtils.parseOctalOrBinary(bArr, ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, 8);
        this.devMinor = (int) TarUtils.parseOctalOrBinary(bArr, 337, 8);
        if (evaluateType(bArr) != 2) {
            bArr = z ? TarUtils.parseName(bArr, 345, 155) : TarUtils.parseName(bArr, 345, 155, zipEncoding);
            z = "/";
            if (isDirectory() != null && this.name.endsWith(z) == null) {
                zipEncoding = new StringBuilder();
                zipEncoding.append(this.name);
                zipEncoding.append(z);
                this.name = zipEncoding.toString();
            }
            if (bArr.length() > null) {
                zipEncoding = new StringBuilder();
                zipEncoding.append(bArr);
                zipEncoding.append(z);
                zipEncoding.append(this.name);
                this.name = zipEncoding.toString();
                return;
            }
            return;
        }
        this.isExtended = TarUtils.parseBoolean(bArr, 482);
        this.realSize = TarUtils.parseOctal(bArr, 483, 12);
    }

    private static String normalizeFileName(String str, boolean z) {
        String toLowerCase = System.getProperty("os.name").toLowerCase(Locale.ENGLISH);
        if (toLowerCase != null) {
            if (toLowerCase.startsWith(Platform.WINDOWS)) {
                if (str.length() > 2) {
                    char charAt = str.charAt(0);
                    if (str.charAt(1) == ':' && ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= Matrix.MATRIX_TYPE_ZERO))) {
                        str = str.substring(2);
                    }
                }
            } else if (toLowerCase.indexOf("netware") > -1) {
                int indexOf = str.indexOf(58);
                if (indexOf != -1) {
                    str = str.substring(indexOf + 1);
                }
            }
        }
        str = str.replace(File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX);
        while (!z && str.startsWith("/")) {
            str = str.substring(1);
        }
        return str;
    }

    private int evaluateType(byte[] bArr) {
        if (ArchiveUtils.matchAsciiBuffer(TarConstants.MAGIC_GNU, bArr, 257, 6)) {
            return 2;
        }
        return ArchiveUtils.matchAsciiBuffer("ustar\u0000", bArr, 257, 6) != null ? 3 : null;
    }
}
