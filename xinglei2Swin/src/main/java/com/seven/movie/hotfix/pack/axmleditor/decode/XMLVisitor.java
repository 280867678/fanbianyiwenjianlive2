package com.seven.movie.hotfix.pack.axmleditor.decode;

import androidx.core.view.InputDeviceCompat;
import com.eclipsesource.v8.Platform;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode.Attribute;
import java.io.PrintStream;
import kotlin.text.Typography;

public class XMLVisitor implements IVisitor {
    private static final String[] DIMENSION_UNITS = new String[]{"px", "dip", "sp", "pt", "in", "mm", "", ""};
    private static final String[] FRACTION_UNITS = new String[]{"%", "%p", "", "", "", "", "", ""};
    private static final float[] RADIX_MULTS = new float[]{0.00390625f, 3.051758E-5f, 1.192093E-7f, 4.656613E-10f};
    private int depth;
    final String intent = "                                ";
    private ResBlock mRes;
    private StringBlock mStrings;
    final int step = 4;

    private String getPackage(int i) {
        return (i >>> 24) == 1 ? "android:" : "";
    }

    public XMLVisitor(StringBlock stringBlock) {
        this.mStrings = stringBlock;
    }

    public void visit(BNSNode bNSNode) {
        int prefix = bNSNode.getPrefix();
        int uri = bNSNode.getUri();
        System.out.println(String.format("xmlns:%s=%s", new Object[]{getStringAt(prefix), getStringAt(uri)}));
        if (bNSNode.hasChild()) {
            for (BXMLNode accept : bNSNode.getChildren()) {
                accept.accept(this);
            }
        }
    }

    public void visit(BTagNode bTagNode) {
        String str = "<";
        if (bTagNode.hasChild()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(getStringAt(bTagNode.getName()));
            print(stringBuilder.toString());
            this.depth++;
            printAttribute(bTagNode.getAttribute());
            String str2 = ">";
            print(str2);
            for (BXMLNode accept : bTagNode.getChildren()) {
                accept.accept(this);
            }
            this.depth--;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("</");
            stringBuilder2.append(getStringAt(bTagNode.getName()));
            stringBuilder2.append(str2);
            print(stringBuilder2.toString());
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(getStringAt(bTagNode.getName()));
        print(stringBuilder.toString());
        printAttribute(bTagNode.getAttribute());
        print("/>");
    }

    public void visit(BTXTNode bTXTNode) {
        print("Text node");
    }

    private void printAttribute(Attribute[] attributeArr) {
        for (Attribute attribute : attributeArr) {
            StringBuilder stringBuilder = new StringBuilder();
            if (attribute.hasNamespace()) {
                stringBuilder.append(Platform.ANDROID);
                stringBuilder.append(':');
            }
            String stringAt = getStringAt(attribute.mName);
            if ("id".equals(stringAt)) {
                System.out.println("hehe");
            }
            stringBuilder.append(stringAt);
            stringBuilder.append('=');
            stringBuilder.append(Typography.quote);
            stringBuilder.append(getAttributeValue(attribute));
            stringBuilder.append(Typography.quote);
            print(stringBuilder.toString());
        }
    }

    private void print(String str) {
        PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("                                ".substring(0, this.depth * 4));
        stringBuilder.append(str);
        printStream.println(stringBuilder.toString());
    }

    private String getStringAt(int i) {
        return this.mStrings.getStringFor(i);
    }

    private int getResIdAt(int i) {
        return this.mRes.getResourceIdAt(i);
    }

    private String getAttributeValue(Attribute attribute) {
        int i = attribute.mType >> 24;
        int i2 = attribute.mValue;
        if (i == 3) {
            return this.mStrings.getStringFor(attribute.mString);
        }
        if (i == 2) {
            return String.format("?%s%08X", new Object[]{getPackage(i2), Integer.valueOf(i2)});
        } else if (i == 1) {
            return String.format("@%s%08X", new Object[]{getPackage(i2), Integer.valueOf(i2)});
        } else if (i == 4) {
            return String.valueOf(Float.intBitsToFloat(i2));
        } else {
            if (i == 17) {
                return String.format("0x%08X", new Object[]{Integer.valueOf(i2)});
            } else if (i == 18) {
                return i2 != 0 ? "true" : "false";
            } else if (i == 5) {
                attribute = new StringBuilder();
                attribute.append(Float.toString(complexToFloat(i2)));
                attribute.append(DIMENSION_UNITS[i2 & 15]);
                return attribute.toString();
            } else if (i == 6) {
                attribute = new StringBuilder();
                attribute.append(Float.toString(complexToFloat(i2)));
                attribute.append(FRACTION_UNITS[i2 & 15]);
                return attribute.toString();
            } else if (i >= 28 && i <= 31) {
                return String.format("#%08X", new Object[]{Integer.valueOf(i2)});
            } else if (i >= 16 && i <= 31) {
                return String.valueOf(i2);
            } else {
                return String.format("<0x%X, type 0x%02X>", new Object[]{Integer.valueOf(i2), Integer.valueOf(i)});
            }
        }
    }

    public static float complexToFloat(int i) {
        return ((float) (i & InputDeviceCompat.SOURCE_ANY)) * RADIX_MULTS[(i >> 4) & 3];
    }
}
