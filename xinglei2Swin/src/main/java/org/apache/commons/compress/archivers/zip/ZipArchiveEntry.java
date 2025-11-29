package org.apache.commons.compress.archivers.zip;

import com.seven.movie.common.utils.IOUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.zip.ExtraFieldUtils.UnparseableExtraField;

public class ZipArchiveEntry extends ZipEntry implements ArchiveEntry {
    private static final byte[] EMPTY = new byte[0];
    public static final int PLATFORM_FAT = 0;
    public static final int PLATFORM_UNIX = 3;
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_SHIFT = 16;
    private long externalAttributes;
    private LinkedHashMap<ZipShort, ZipExtraField> extraFields;
    private GeneralPurposeBit gpb;
    private int internalAttributes;
    private int method;
    private String name;
    private int platform;
    private byte[] rawName;
    private long size;
    private UnparseableExtraFieldData unparseableExtra;

    public ZipArchiveEntry(String str) {
        super(str);
        this.method = -1;
        this.size = -1;
        this.internalAttributes = 0;
        this.platform = 0;
        this.externalAttributes = 0;
        this.extraFields = null;
        this.unparseableExtra = null;
        this.name = null;
        this.rawName = null;
        this.gpb = new GeneralPurposeBit();
        setName(str);
    }

    public ZipArchiveEntry(ZipEntry zipEntry) throws ZipException {
        super(zipEntry);
        this.method = -1;
        this.size = -1;
        this.internalAttributes = 0;
        this.platform = 0;
        this.externalAttributes = 0;
        this.extraFields = null;
        this.unparseableExtra = null;
        this.name = null;
        this.rawName = null;
        this.gpb = new GeneralPurposeBit();
        setName(zipEntry.getName());
        byte[] extra = zipEntry.getExtra();
        if (extra != null) {
            setExtraFields(ExtraFieldUtils.parse(extra, true, UnparseableExtraField.READ));
        } else {
            setExtra();
        }
        setMethod(zipEntry.getMethod());
        this.size = zipEntry.getSize();
    }

    public ZipArchiveEntry(ZipArchiveEntry zipArchiveEntry) throws ZipException {
        this((ZipEntry) zipArchiveEntry);
        setInternalAttributes(zipArchiveEntry.getInternalAttributes());
        setExternalAttributes(zipArchiveEntry.getExternalAttributes());
        setExtraFields(zipArchiveEntry.getExtraFields(true));
    }

    protected ZipArchiveEntry() {
        this("");
    }

    public ZipArchiveEntry(File file, String str) {
        if (file.isDirectory()) {
            String str2 = "/";
            if (!str.endsWith(str2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(str2);
                str = stringBuilder.toString();
            }
        }
        this(str);
        if (file.isFile() != null) {
            setSize(file.length());
        }
        setTime(file.lastModified());
    }

    public Object clone() {
        ZipArchiveEntry zipArchiveEntry = (ZipArchiveEntry) super.clone();
        zipArchiveEntry.setInternalAttributes(getInternalAttributes());
        zipArchiveEntry.setExternalAttributes(getExternalAttributes());
        zipArchiveEntry.setExtraFields(getExtraFields(true));
        return zipArchiveEntry;
    }

    public int getMethod() {
        return this.method;
    }

    public void setMethod(int i) {
        if (i >= 0) {
            this.method = i;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ZIP compression method can not be negative: ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int getInternalAttributes() {
        return this.internalAttributes;
    }

    public void setInternalAttributes(int i) {
        this.internalAttributes = i;
    }

    public long getExternalAttributes() {
        return this.externalAttributes;
    }

    public void setExternalAttributes(long j) {
        this.externalAttributes = j;
    }

    public void setUnixMode(int i) {
        int i2 = 0;
        i = ((i & 128) == 0 ? 1 : 0) | (i << 16);
        if (isDirectory()) {
            i2 = 16;
        }
        setExternalAttributes((long) (i | i2));
        this.platform = 3;
    }

    public int getUnixMode() {
        return this.platform != 3 ? 0 : (int) ((getExternalAttributes() >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    public boolean isUnixSymlink() {
        return (getUnixMode() & 40960) == 40960;
    }

    public int getPlatform() {
        return this.platform;
    }

    protected void setPlatform(int i) {
        this.platform = i;
    }

    public void setExtraFields(ZipExtraField[] zipExtraFieldArr) {
        this.extraFields = new LinkedHashMap();
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            if (zipExtraField instanceof UnparseableExtraFieldData) {
                this.unparseableExtra = (UnparseableExtraFieldData) zipExtraField;
            } else {
                this.extraFields.put(zipExtraField.getHeaderId(), zipExtraField);
            }
        }
        setExtra();
    }

    public ZipExtraField[] getExtraFields() {
        return getExtraFields(false);
    }

    public ZipExtraField[] getExtraFields(boolean z) {
        LinkedHashMap linkedHashMap = this.extraFields;
        if (linkedHashMap == null) {
            ZipExtraField[] zipExtraFieldArr;
            if (z) {
                if (this.unparseableExtra) {
                    zipExtraFieldArr = new ZipExtraField[]{this.unparseableExtra};
                    return zipExtraFieldArr;
                }
            }
            zipExtraFieldArr = new ZipExtraField[0];
            return zipExtraFieldArr;
        }
        List arrayList = new ArrayList(linkedHashMap.values());
        if (z) {
            z = this.unparseableExtra;
            if (z) {
                arrayList.add(z);
            }
        }
        return (ZipExtraField[]) arrayList.toArray(new ZipExtraField[0]);
    }

    public void addExtraField(ZipExtraField zipExtraField) {
        if (zipExtraField instanceof UnparseableExtraFieldData) {
            this.unparseableExtra = (UnparseableExtraFieldData) zipExtraField;
        } else {
            if (this.extraFields == null) {
                this.extraFields = new LinkedHashMap();
            }
            this.extraFields.put(zipExtraField.getHeaderId(), zipExtraField);
        }
        setExtra();
    }

    public void addAsFirstExtraField(ZipExtraField zipExtraField) {
        if (zipExtraField instanceof UnparseableExtraFieldData) {
            this.unparseableExtra = (UnparseableExtraFieldData) zipExtraField;
        } else {
            Map map = this.extraFields;
            this.extraFields = new LinkedHashMap();
            this.extraFields.put(zipExtraField.getHeaderId(), zipExtraField);
            if (map != null) {
                map.remove(zipExtraField.getHeaderId());
                this.extraFields.putAll(map);
            }
        }
        setExtra();
    }

    public void removeExtraField(ZipShort zipShort) {
        LinkedHashMap linkedHashMap = this.extraFields;
        if (linkedHashMap == null) {
            throw new NoSuchElementException();
        } else if (linkedHashMap.remove(zipShort) != null) {
            setExtra();
        } else {
            throw new NoSuchElementException();
        }
    }

    public void removeUnparseableExtraFieldData() {
        if (this.unparseableExtra != null) {
            this.unparseableExtra = null;
            setExtra();
            return;
        }
        throw new NoSuchElementException();
    }

    public ZipExtraField getExtraField(ZipShort zipShort) {
        LinkedHashMap linkedHashMap = this.extraFields;
        return linkedHashMap != null ? (ZipExtraField) linkedHashMap.get(zipShort) : null;
    }

    public UnparseableExtraFieldData getUnparseableExtraFieldData() {
        return this.unparseableExtra;
    }

    public void setExtra(byte[] bArr) throws RuntimeException {
        try {
            mergeExtraFields(ExtraFieldUtils.parse(bArr, true, UnparseableExtraField.READ), true);
        } catch (byte[] bArr2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error parsing extra fields for entry: ");
            stringBuilder.append(getName());
            stringBuilder.append(" - ");
            stringBuilder.append(bArr2.getMessage());
            throw new RuntimeException(stringBuilder.toString(), bArr2);
        }
    }

    protected void setExtra() {
        super.setExtra(ExtraFieldUtils.mergeLocalFileDataData(getExtraFields(true)));
    }

    public void setCentralDirectoryExtra(byte[] bArr) {
        try {
            mergeExtraFields(ExtraFieldUtils.parse(bArr, false, UnparseableExtraField.READ), false);
        } catch (byte[] bArr2) {
            throw new RuntimeException(bArr2.getMessage(), bArr2);
        }
    }

    public byte[] getLocalFileDataExtra() {
        byte[] extra = getExtra();
        return extra != null ? extra : EMPTY;
    }

    public byte[] getCentralDirectoryExtra() {
        return ExtraFieldUtils.mergeCentralDirectoryData(getExtraFields(true));
    }

    public String getName() {
        String str = this.name;
        return str == null ? super.getName() : str;
    }

    public boolean isDirectory() {
        return getName().endsWith("/");
    }

    protected void setName(String str) {
        if (str != null && getPlatform() == 0 && str.indexOf("/") == -1) {
            str = str.replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX);
        }
        this.name = str;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        if (j >= 0) {
            this.size = j;
            return;
        }
        throw new IllegalArgumentException("invalid entry size");
    }

    protected void setName(String str, byte[] bArr) {
        setName(str);
        this.rawName = bArr;
    }

    public byte[] getRawName() {
        Object obj = this.rawName;
        if (obj == null) {
            return null;
        }
        Object obj2 = new byte[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj.length);
        return obj2;
    }

    public int hashCode() {
        return getName().hashCode();
    }

    public GeneralPurposeBit getGeneralPurposeBit() {
        return this.gpb;
    }

    public void setGeneralPurposeBit(GeneralPurposeBit generalPurposeBit) {
        this.gpb = generalPurposeBit;
    }

    private void mergeExtraFields(ZipExtraField[] zipExtraFieldArr, boolean z) throws ZipException {
        if (this.extraFields == null) {
            setExtraFields(zipExtraFieldArr);
            return;
        }
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            ZipExtraField zipExtraField2;
            if (zipExtraField instanceof UnparseableExtraFieldData) {
                zipExtraField2 = this.unparseableExtra;
            } else {
                zipExtraField2 = getExtraField(zipExtraField.getHeaderId());
            }
            if (zipExtraField2 == null) {
                addExtraField(zipExtraField);
            } else if (z) {
                r3 = zipExtraField.getLocalFileDataData();
                zipExtraField2.parseFromLocalFileData(r3, 0, r3.length);
            } else {
                r3 = zipExtraField.getCentralDirectoryData();
                zipExtraField2.parseFromCentralDirectoryData(r3, 0, r3.length);
            }
        }
        setExtra();
    }

    public Date getLastModifiedDate() {
        return new Date(getTime());
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                ZipArchiveEntry zipArchiveEntry = (ZipArchiveEntry) obj;
                String name = getName();
                String name2 = zipArchiveEntry.getName();
                if (name == null) {
                    if (name2 != null) {
                        return false;
                    }
                } else if (!name.equals(name2)) {
                    return false;
                }
                name = getComment();
                Object comment = zipArchiveEntry.getComment();
                String str = "";
                if (name == null) {
                    name = str;
                }
                if (comment == null) {
                    comment = str;
                }
                if (getTime() != zipArchiveEntry.getTime() || !r2.equals(r3) || getInternalAttributes() != zipArchiveEntry.getInternalAttributes() || getPlatform() != zipArchiveEntry.getPlatform() || getExternalAttributes() != zipArchiveEntry.getExternalAttributes() || getMethod() != zipArchiveEntry.getMethod() || getSize() != zipArchiveEntry.getSize() || getCrc() != zipArchiveEntry.getCrc() || getCompressedSize() != zipArchiveEntry.getCompressedSize() || !Arrays.equals(getCentralDirectoryExtra(), zipArchiveEntry.getCentralDirectoryExtra()) || !Arrays.equals(getLocalFileDataExtra(), zipArchiveEntry.getLocalFileDataExtra()) || this.gpb.equals(zipArchiveEntry.gpb) == null) {
                    z = false;
                }
                return z;
            }
        }
        return false;
    }
}
