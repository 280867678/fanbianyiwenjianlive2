package com.googlecode.mp4parser.boxes.microsoft;

import com.alipay.sdk.util.i;
import com.googlecode.mp4parser.AbstractBox;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Iterator;
import java.util.Vector;

public class XtraBox extends AbstractBox {
    private static final long FILETIME_EPOCH_DIFF = 11644473600000L;
    private static final long FILETIME_ONE_MILLISECOND = 10000;
    public static final int MP4_XTRA_BT_FILETIME = 21;
    public static final int MP4_XTRA_BT_GUID = 72;
    public static final int MP4_XTRA_BT_INT64 = 19;
    public static final int MP4_XTRA_BT_UNICODE = 8;
    public static final String TYPE = "Xtra";
    ByteBuffer data;
    private boolean successfulParse = false;
    Vector<XtraBox$XtraTag> tags = new Vector();

    private static long millisToFiletime(long j) {
        return (j + FILETIME_EPOCH_DIFF) * FILETIME_ONE_MILLISECOND;
    }

    public XtraBox() {
        super(TYPE);
    }

    public XtraBox(String str) {
        super(str);
    }

    protected long getContentSize() {
        int detailSize;
        if (this.successfulParse) {
            detailSize = detailSize();
        } else {
            detailSize = this.data.limit();
        }
        return (long) detailSize;
    }

    private int detailSize() {
        int i = 0;
        for (int i2 = 0; i2 < this.tags.size(); i2++) {
            i += XtraBox$XtraTag.access$000((XtraBox$XtraTag) this.tags.elementAt(i2));
        }
        return i;
    }

    public String toString() {
        if (!isParsed()) {
            parseDetails();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("XtraBox[");
        Iterator it = this.tags.iterator();
        while (it.hasNext()) {
            XtraBox$XtraTag xtraBox$XtraTag = (XtraBox$XtraTag) it.next();
            Iterator it2 = XtraBox$XtraTag.access$100(xtraBox$XtraTag).iterator();
            while (it2.hasNext()) {
                XtraBox$XtraValue xtraBox$XtraValue = (XtraBox$XtraValue) it2.next();
                stringBuffer.append(XtraBox$XtraTag.access$200(xtraBox$XtraTag));
                stringBuffer.append("=");
                stringBuffer.append(xtraBox$XtraValue.toString());
                stringBuffer.append(i.b);
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        this.data = byteBuffer.slice();
        this.successfulParse = false;
        try {
            this.tags.clear();
            while (byteBuffer.remaining() > 0) {
                XtraBox$XtraTag xtraBox$XtraTag = new XtraBox$XtraTag(null);
                XtraBox$XtraTag.access$400(xtraBox$XtraTag, byteBuffer);
                this.tags.addElement(xtraBox$XtraTag);
            }
            int detailSize = detailSize();
            if (remaining == detailSize) {
                this.successfulParse = true;
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Improperly handled Xtra tag: Calculated sizes don't match ( ");
            stringBuilder.append(remaining);
            stringBuilder.append("/");
            stringBuilder.append(detailSize);
            stringBuilder.append(")");
            throw new RuntimeException(stringBuilder.toString());
        } catch (Exception e) {
            this.successfulParse = false;
            PrintStream printStream = System.err;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Malformed Xtra Tag detected: ");
            stringBuilder2.append(e.toString());
            printStream.println(stringBuilder2.toString());
            e.printStackTrace();
            byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
        } catch (Throwable th) {
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        if (this.successfulParse) {
            for (int i = 0; i < this.tags.size(); i++) {
                XtraBox$XtraTag.access$500((XtraBox$XtraTag) this.tags.elementAt(i), byteBuffer);
            }
            return;
        }
        this.data.rewind();
        byteBuffer.put(this.data);
    }

    public String[] getAllTagNames() {
        String[] strArr = new String[this.tags.size()];
        for (int i = 0; i < this.tags.size(); i++) {
            strArr[i] = XtraBox$XtraTag.access$200((XtraBox$XtraTag) this.tags.elementAt(i));
        }
        return strArr;
    }

    public String getFirstStringValue(String str) {
        for (Object obj : getValues(str)) {
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    public Date getFirstDateValue(String str) {
        for (Object obj : getValues(str)) {
            if (obj instanceof Date) {
                return (Date) obj;
            }
        }
        return null;
    }

    public Long getFirstLongValue(String str) {
        for (Object obj : getValues(str)) {
            if (obj instanceof Long) {
                return (Long) obj;
            }
        }
        return null;
    }

    public Object[] getValues(String str) {
        str = getTagByName(str);
        int i = 0;
        if (str == null) {
            return new Object[0];
        }
        Object[] objArr = new Object[XtraBox$XtraTag.access$100(str).size()];
        while (i < XtraBox$XtraTag.access$100(str).size()) {
            objArr[i] = XtraBox$XtraValue.access$600((XtraBox$XtraValue) XtraBox$XtraTag.access$100(str).elementAt(i));
            i++;
        }
        return objArr;
    }

    public void removeTag(String str) {
        str = getTagByName(str);
        if (str != null) {
            this.tags.remove(str);
        }
    }

    public void setTagValues(String str, String[] strArr) {
        removeTag(str);
        XtraBox$XtraTag xtraBox$XtraTag = new XtraBox$XtraTag(str, null);
        for (String xtraBox$XtraValue : strArr) {
            XtraBox$XtraTag.access$100(xtraBox$XtraTag).addElement(new XtraBox$XtraValue(xtraBox$XtraValue, null));
        }
        this.tags.addElement(xtraBox$XtraTag);
    }

    public void setTagValue(String str, String str2) {
        setTagValues(str, new String[]{str2});
    }

    public void setTagValue(String str, Date date) {
        removeTag(str);
        XtraBox$XtraTag xtraBox$XtraTag = new XtraBox$XtraTag(str, null);
        XtraBox$XtraTag.access$100(xtraBox$XtraTag).addElement(new XtraBox$XtraValue(date, null));
        this.tags.addElement(xtraBox$XtraTag);
    }

    public void setTagValue(String str, long j) {
        removeTag(str);
        XtraBox$XtraTag xtraBox$XtraTag = new XtraBox$XtraTag(str, null);
        XtraBox$XtraTag.access$100(xtraBox$XtraTag).addElement(new XtraBox$XtraValue(j, null));
        this.tags.addElement(xtraBox$XtraTag);
    }

    private XtraBox$XtraTag getTagByName(String str) {
        Iterator it = this.tags.iterator();
        while (it.hasNext()) {
            XtraBox$XtraTag xtraBox$XtraTag = (XtraBox$XtraTag) it.next();
            if (XtraBox$XtraTag.access$200(xtraBox$XtraTag).equals(str)) {
                return xtraBox$XtraTag;
            }
        }
        return null;
    }

    private static long filetimeToMillis(long j) {
        return (j / FILETIME_ONE_MILLISECOND) - FILETIME_EPOCH_DIFF;
    }

    private static void writeAsciiString(ByteBuffer byteBuffer, String str) {
        try {
            byteBuffer.put(str.getBytes("US-ASCII"));
        } catch (ByteBuffer byteBuffer2) {
            throw new RuntimeException("Shouldn't happen", byteBuffer2);
        }
    }

    private static String readAsciiString(ByteBuffer byteBuffer, int i) {
        i = new byte[i];
        byteBuffer.get(i);
        try {
            return new String(i, "US-ASCII");
        } catch (ByteBuffer byteBuffer2) {
            throw new RuntimeException("Shouldn't happen", byteBuffer2);
        }
    }

    private static String readUtf16String(ByteBuffer byteBuffer, int i) {
        i = (i / 2) - 1;
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            cArr[i2] = byteBuffer.getChar();
        }
        byteBuffer.getChar();
        return new String(cArr);
    }

    private static void writeUtf16String(ByteBuffer byteBuffer, String str) {
        str = str.toCharArray();
        for (char putChar : str) {
            byteBuffer.putChar(putChar);
        }
        byteBuffer.putChar('\u0000');
    }
}
