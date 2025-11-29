package com.googlecode.mp4parser.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class ContentInformationBox extends AbstractFullBox {
    public static final String TYPE = "cinf";
    Map<String, String> brandEntries = new LinkedHashMap();
    String codecs;
    Map<String, String> idEntries = new LinkedHashMap();
    String languages;
    String mimeSubtypeName;
    String profileLevelIdc;
    String protection;

    public ContentInformationBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        long utf8StringLengthInBytes = (((((((long) (Utf8.utf8StringLengthInBytes(this.mimeSubtypeName) + 1)) + 4) + ((long) (Utf8.utf8StringLengthInBytes(this.profileLevelIdc) + 1))) + ((long) (Utf8.utf8StringLengthInBytes(this.codecs) + 1))) + ((long) (Utf8.utf8StringLengthInBytes(this.protection) + 1))) + ((long) (Utf8.utf8StringLengthInBytes(this.languages) + 1))) + 1;
        for (Entry entry : this.brandEntries.entrySet()) {
            utf8StringLengthInBytes = (utf8StringLengthInBytes + ((long) (Utf8.utf8StringLengthInBytes((String) entry.getKey()) + 1))) + ((long) (Utf8.utf8StringLengthInBytes((String) entry.getValue()) + 1));
        }
        utf8StringLengthInBytes++;
        for (Entry entry2 : this.idEntries.entrySet()) {
            utf8StringLengthInBytes = (utf8StringLengthInBytes + ((long) (Utf8.utf8StringLengthInBytes((String) entry2.getKey()) + 1))) + ((long) (Utf8.utf8StringLengthInBytes((String) entry2.getValue()) + 1));
        }
        return utf8StringLengthInBytes;
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, this.mimeSubtypeName);
        IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, this.profileLevelIdc);
        IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, this.codecs);
        IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, this.protection);
        IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, this.languages);
        IsoTypeWriter.writeUInt8(byteBuffer, this.brandEntries.size());
        for (Entry entry : this.brandEntries.entrySet()) {
            IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, (String) entry.getKey());
            IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, (String) entry.getValue());
        }
        IsoTypeWriter.writeUInt8(byteBuffer, this.idEntries.size());
        for (Entry entry2 : this.idEntries.entrySet()) {
            IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, (String) entry2.getKey());
            IsoTypeWriter.writeZeroTermUtf8String(byteBuffer, (String) entry2.getValue());
        }
    }

    protected void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.mimeSubtypeName = IsoTypeReader.readString(byteBuffer);
        this.profileLevelIdc = IsoTypeReader.readString(byteBuffer);
        this.codecs = IsoTypeReader.readString(byteBuffer);
        this.protection = IsoTypeReader.readString(byteBuffer);
        this.languages = IsoTypeReader.readString(byteBuffer);
        int readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        while (true) {
            int i = readUInt8 - 1;
            if (readUInt8 <= 0) {
                break;
            }
            this.brandEntries.put(IsoTypeReader.readString(byteBuffer), IsoTypeReader.readString(byteBuffer));
            readUInt8 = i;
        }
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        while (true) {
            i = readUInt8 - 1;
            if (readUInt8 > 0) {
                this.idEntries.put(IsoTypeReader.readString(byteBuffer), IsoTypeReader.readString(byteBuffer));
                readUInt8 = i;
            } else {
                return;
            }
        }
    }

    public String getMimeSubtypeName() {
        return this.mimeSubtypeName;
    }

    public void setMimeSubtypeName(String str) {
        this.mimeSubtypeName = str;
    }

    public String getProfileLevelIdc() {
        return this.profileLevelIdc;
    }

    public void setProfileLevelIdc(String str) {
        this.profileLevelIdc = str;
    }

    public String getCodecs() {
        return this.codecs;
    }

    public void setCodecs(String str) {
        this.codecs = str;
    }

    public String getProtection() {
        return this.protection;
    }

    public void setProtection(String str) {
        this.protection = str;
    }

    public String getLanguages() {
        return this.languages;
    }

    public void setLanguages(String str) {
        this.languages = str;
    }

    public Map<String, String> getBrandEntries() {
        return this.brandEntries;
    }

    public void setBrandEntries(Map<String, String> map) {
        this.brandEntries = map;
    }

    public Map<String, String> getIdEntries() {
        return this.idEntries;
    }

    public void setIdEntries(Map<String, String> map) {
        this.idEntries = map;
    }
}
