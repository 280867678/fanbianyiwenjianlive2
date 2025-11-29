package org.jsoup.nodes;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import kotlin.text.Typography;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document.OutputSettings;
import org.jsoup.nodes.Document.OutputSettings.Syntax;

public class DocumentType extends LeafNode {
    private static final String NAME = "name";
    private static final String PUBLIC_ID = "publicId";
    public static final String PUBLIC_KEY = "PUBLIC";
    private static final String PUB_SYS_KEY = "pubSysKey";
    private static final String SYSTEM_ID = "systemId";
    public static final String SYSTEM_KEY = "SYSTEM";

    public String nodeName() {
        return "#doctype";
    }

    void outerHtmlTail(Appendable appendable, int i, OutputSettings outputSettings) {
    }

    public /* bridge */ /* synthetic */ String absUrl(String str) {
        return super.absUrl(str);
    }

    public /* bridge */ /* synthetic */ String attr(String str) {
        return super.attr(str);
    }

    public /* bridge */ /* synthetic */ Node attr(String str, String str2) {
        return super.attr(str, str2);
    }

    public /* bridge */ /* synthetic */ String baseUri() {
        return super.baseUri();
    }

    public /* bridge */ /* synthetic */ int childNodeSize() {
        return super.childNodeSize();
    }

    public /* bridge */ /* synthetic */ Node empty() {
        return super.empty();
    }

    public /* bridge */ /* synthetic */ boolean hasAttr(String str) {
        return super.hasAttr(str);
    }

    public /* bridge */ /* synthetic */ Node removeAttr(String str) {
        return super.removeAttr(str);
    }

    public DocumentType(String str, String str2, String str3) {
        Validate.notNull(str);
        Validate.notNull(str2);
        Validate.notNull(str3);
        attr("name", str);
        attr(PUBLIC_ID, str2);
        attr(SYSTEM_ID, str3);
        updatePubSyskey();
    }

    public void setPubSysKey(String str) {
        if (str != null) {
            attr(PUB_SYS_KEY, str);
        }
    }

    private void updatePubSyskey() {
        boolean has = has(PUBLIC_ID);
        String str = PUB_SYS_KEY;
        if (has) {
            attr(str, PUBLIC_KEY);
        } else if (has(SYSTEM_ID)) {
            attr(str, SYSTEM_KEY);
        }
    }

    public String name() {
        return attr("name");
    }

    public String publicId() {
        return attr(PUBLIC_ID);
    }

    public String systemId() {
        return attr(SYSTEM_ID);
    }

    void outerHtmlHead(Appendable appendable, int i, OutputSettings outputSettings) throws IOException {
        i = outputSettings.syntax();
        outputSettings = Syntax.html;
        String str = SYSTEM_ID;
        String str2 = PUBLIC_ID;
        if (i == outputSettings && has(str2) == 0 && has(str) == 0) {
            appendable.append("<!doctype");
        } else {
            appendable.append("<!DOCTYPE");
        }
        i = "name";
        outputSettings = has(i);
        CharSequence charSequence = ConstantUtils.PLACEHOLDER_STR_ONE;
        if (outputSettings != null) {
            appendable.append(charSequence).append(attr(i));
        }
        i = PUB_SYS_KEY;
        if (has(i) != null) {
            appendable.append(charSequence).append(attr(i));
        }
        charSequence = " \"";
        if (has(str2) != 0) {
            appendable.append(charSequence).append(attr(str2)).append(Typography.quote);
        }
        if (has(str) != 0) {
            appendable.append(charSequence).append(attr(str)).append(Typography.quote);
        }
        appendable.append(62);
    }

    private boolean has(String str) {
        return StringUtil.isBlank(attr(str)) ^ 1;
    }
}
