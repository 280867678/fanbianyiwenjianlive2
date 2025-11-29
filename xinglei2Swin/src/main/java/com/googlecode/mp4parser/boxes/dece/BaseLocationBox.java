package com.googlecode.mp4parser.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;

public class BaseLocationBox extends AbstractFullBox {
    public static final String TYPE = "bloc";
    String baseLocation;
    String purchaseLocation;

    protected long getContentSize() {
        return 1028;
    }

    public BaseLocationBox() {
        super(TYPE);
        String str = "";
        this.baseLocation = str;
        this.purchaseLocation = str;
    }

    public BaseLocationBox(String str, String str2) {
        super(TYPE);
        String str3 = "";
        this.baseLocation = str3;
        this.purchaseLocation = str3;
        this.baseLocation = str;
        this.purchaseLocation = str2;
    }

    public String getBaseLocation() {
        return this.baseLocation;
    }

    public void setBaseLocation(String str) {
        this.baseLocation = str;
    }

    public String getPurchaseLocation() {
        return this.purchaseLocation;
    }

    public void setPurchaseLocation(String str) {
        this.purchaseLocation = str;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.baseLocation = IsoTypeReader.readString(byteBuffer);
        byteBuffer.get(new byte[((256 - Utf8.utf8StringLengthInBytes(this.baseLocation)) - 1)]);
        this.purchaseLocation = IsoTypeReader.readString(byteBuffer);
        byteBuffer.get(new byte[((256 - Utf8.utf8StringLengthInBytes(this.purchaseLocation)) - 1)]);
        byteBuffer.get(new byte[512]);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(Utf8.convert(this.baseLocation));
        byteBuffer.put(new byte[(256 - Utf8.utf8StringLengthInBytes(this.baseLocation))]);
        byteBuffer.put(Utf8.convert(this.purchaseLocation));
        byteBuffer.put(new byte[(256 - Utf8.utf8StringLengthInBytes(this.purchaseLocation))]);
        byteBuffer.put(new byte[512]);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r4 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
        if (r5 == 0) goto L_0x0035;
    L_0x0007:
        r2 = com.googlecode.mp4parser.boxes.dece.BaseLocationBox.class;
        r3 = r5.getClass();
        if (r2 == r3) goto L_0x0010;
    L_0x000f:
        goto L_0x0035;
    L_0x0010:
        r5 = (com.googlecode.mp4parser.boxes.dece.BaseLocationBox) r5;
        r2 = r4.baseLocation;
        if (r2 == 0) goto L_0x001f;
    L_0x0016:
        r3 = r5.baseLocation;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0024;
    L_0x001e:
        goto L_0x0023;
    L_0x001f:
        r2 = r5.baseLocation;
        if (r2 == 0) goto L_0x0024;
    L_0x0023:
        return r1;
    L_0x0024:
        r2 = r4.purchaseLocation;
        r5 = r5.purchaseLocation;
        if (r2 == 0) goto L_0x0031;
    L_0x002a:
        r5 = r2.equals(r5);
        if (r5 != 0) goto L_0x0034;
    L_0x0030:
        goto L_0x0033;
    L_0x0031:
        if (r5 == 0) goto L_0x0034;
    L_0x0033:
        return r1;
    L_0x0034:
        return r0;
    L_0x0035:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.boxes.dece.BaseLocationBox.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        String str = this.baseLocation;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.purchaseLocation;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BaseLocationBox{baseLocation='");
        stringBuilder.append(this.baseLocation);
        stringBuilder.append('\'');
        stringBuilder.append(", purchaseLocation='");
        stringBuilder.append(this.purchaseLocation);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
