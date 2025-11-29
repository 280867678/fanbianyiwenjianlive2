package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;

public class RatingBox extends AbstractFullBox {
    public static final String TYPE = "rtng";
    private String language;
    private String ratingCriteria;
    private String ratingEntity;
    private String ratingInfo;

    public RatingBox() {
        super(TYPE);
    }

    public void setRatingEntity(String str) {
        this.ratingEntity = str;
    }

    public void setRatingCriteria(String str) {
        this.ratingCriteria = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setRatingInfo(String str) {
        this.ratingInfo = str;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getRatingEntity() {
        return this.ratingEntity;
    }

    public String getRatingCriteria() {
        return this.ratingCriteria;
    }

    public String getRatingInfo() {
        return this.ratingInfo;
    }

    protected long getContentSize() {
        return (long) (Utf8.utf8StringLengthInBytes(this.ratingInfo) + 15);
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.ratingEntity = IsoTypeReader.read4cc(byteBuffer);
        this.ratingCriteria = IsoTypeReader.read4cc(byteBuffer);
        this.language = IsoTypeReader.readIso639(byteBuffer);
        this.ratingInfo = IsoTypeReader.readString(byteBuffer);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(IsoFile.fourCCtoBytes(this.ratingEntity));
        byteBuffer.put(IsoFile.fourCCtoBytes(this.ratingCriteria));
        IsoTypeWriter.writeIso639(byteBuffer, this.language);
        byteBuffer.put(Utf8.convert(this.ratingInfo));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RatingBox[language=");
        stringBuilder.append(getLanguage());
        stringBuilder.append("ratingEntity=");
        stringBuilder.append(getRatingEntity());
        stringBuilder.append(";ratingCriteria=");
        stringBuilder.append(getRatingCriteria());
        stringBuilder.append(";language=");
        stringBuilder.append(getLanguage());
        stringBuilder.append(";ratingInfo=");
        stringBuilder.append(getRatingInfo());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
