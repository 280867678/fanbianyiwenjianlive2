package com.seven.movie.hotfix.pack.axmleditor.decode;

import androidx.core.view.InputDeviceCompat;
import com.eclipsesource.v8.Platform;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import java.io.PrintStream;
import kotlin.text.Typography;

/* loaded from: classes12.dex */
public class XMLVisitor implements IVisitor {
    private int depth;
    private ResBlock mRes;
    private StringBlock mStrings;
    private static final float[] RADIX_MULTS = {0.00390625f, 3.051758E-5f, 1.192093E-7f, 4.656613E-10f};
    private static final String[] DIMENSION_UNITS = {"px", "dip", "sp", "pt", "in", "mm", "", ""};
    private static final String[] FRACTION_UNITS = {"%", "%p", "", "", "", "", "", ""};
    final String intent = "                                ";
    final int step = 4;

    private String getPackage(int i) {
        return (i >>> 24) == 1 ? "android:" : "";
    }

    public XMLVisitor(StringBlock stringBlock) {
        this.mStrings = stringBlock;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IVisitor
    public void visit(BNSNode bNSNode) {
        System.out.println(String.format("xmlns:%s=%s", getStringAt(bNSNode.getPrefix()), getStringAt(bNSNode.getUri())));
        if (bNSNode.hasChild()) {
            for (BXMLNode bXMLNode : bNSNode.getChildren()) {
                bXMLNode.accept(this);
            }
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IVisitor
    public void visit(BTagNode bTagNode) {
        if (!bTagNode.hasChild()) {
            print("<" + getStringAt(bTagNode.getName()));
            printAttribute(bTagNode.getAttribute());
            print("/>");
            return;
        }
        print("<" + getStringAt(bTagNode.getName()));
        this.depth = this.depth + 1;
        printAttribute(bTagNode.getAttribute());
        print(">");
        for (BXMLNode bXMLNode : bTagNode.getChildren()) {
            bXMLNode.accept(this);
        }
        this.depth--;
        print("</" + getStringAt(bTagNode.getName()) + ">");
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.decode.IVisitor
    public void visit(BTXTNode bTXTNode) {
        print("Text node");
    }

    private void printAttribute(BTagNode.Attribute[] attributeArr) {
        for (BTagNode.Attribute attribute : attributeArr) {
            StringBuilder sb = new StringBuilder();
            if (attribute.hasNamespace()) {
                sb.append(Platform.ANDROID);
                sb.append(':');
            }
            String stringAt = getStringAt(attribute.mName);
            if ("id".equals(stringAt)) {
                System.out.println("hehe");
            }
            sb.append(stringAt);
            sb.append('=');
            sb.append(Typography.quote);
            sb.append(getAttributeValue(attribute));
            sb.append(Typography.quote);
            print(sb.toString());
        }
    }

    private void print(String str) {
        PrintStream printStream = System.out;
        printStream.println("                                ".substring(0, this.depth * 4) + str);
    }

    private String getStringAt(int i) {
        return this.mStrings.getStringFor(i);
    }

    private int getResIdAt(int i) {
        return this.mRes.getResourceIdAt(i);
    }

    private String getAttributeValue(BTagNode.Attribute attribute) {
        int i = attribute.mType >> 24;
        int i2 = attribute.mValue;
        if (i == 3) {
            return this.mStrings.getStringFor(attribute.mString);
        }
        if (i == 2) {
            return String.format("?%s%08X", getPackage(i2), Integer.valueOf(i2));
        }
        if (i == 1) {
            return String.format("@%s%08X", getPackage(i2), Integer.valueOf(i2));
        }
        if (i == 4) {
            return String.valueOf(Float.intBitsToFloat(i2));
        }
        if (i == 17) {
            return String.format("0x%08X", Integer.valueOf(i2));
        }
        if (i == 18) {
            return i2 != 0 ? "true" : "false";
        }
        if (i == 5) {
            return Float.toString(complexToFloat(i2)) + DIMENSION_UNITS[i2 & 15];
        } else if (i != 6) {
            return (i < 28 || i > 31) ? (i < 16 || i > 31) ? String.format("<0x%X, type 0x%02X>", Integer.valueOf(i2), Integer.valueOf(i)) : String.valueOf(i2) : String.format("#%08X", Integer.valueOf(i2));
        } else {
            return Float.toString(complexToFloat(i2)) + FRACTION_UNITS[i2 & 15];
        }
    }

    public static float complexToFloat(int i) {
        return (i & InputDeviceCompat.SOURCE_ANY) * RADIX_MULTS[(i >> 4) & 3];
    }
}
