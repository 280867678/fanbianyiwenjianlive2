package org.jsoup.nodes;

import com.alipay.sdk.packet.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.DebugKt;
import org.eclipse.jetty.http.HttpMethods;
import org.jsoup.Connection;
import org.jsoup.Connection.KeyVal;
import org.jsoup.Connection.Method;
import org.jsoup.Jsoup;
import org.jsoup.helper.HttpConnection;
import org.jsoup.helper.Validate;
import org.jsoup.parser.Tag;
import org.jsoup.select.Elements;

public class FormElement extends Element {
    private final Elements elements = new Elements();

    public FormElement(Tag tag, String str, Attributes attributes) {
        super(tag, str, attributes);
    }

    public Elements elements() {
        return this.elements;
    }

    public FormElement addElement(Element element) {
        this.elements.add(element);
        return this;
    }

    protected void removeChild(Node node) {
        super.removeChild(node);
        this.elements.remove(node);
    }

    public Connection submit() {
        String str = "action";
        str = hasAttr(str) ? absUrl(str) : baseUri();
        Validate.notEmpty(str, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing.");
        return Jsoup.connect(str).data(formData()).method(attr(e.q).toUpperCase().equals(HttpMethods.POST) ? Method.POST : Method.GET);
    }

    public List<KeyVal> formData() {
        List arrayList = new ArrayList();
        Iterator it = this.elements.iterator();
        while (it.hasNext()) {
            Element element = (Element) it.next();
            if (element.tag().isFormSubmittable()) {
                if (!element.hasAttr("disabled")) {
                    String attr = element.attr("name");
                    if (attr.length() != 0) {
                        String attr2 = element.attr("type");
                        if (!attr2.equalsIgnoreCase("button")) {
                            if ("select".equals(element.normalName())) {
                                Object obj = null;
                                Iterator it2 = element.select("option[selected]").iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(HttpConnection.KeyVal.create(attr, ((Element) it2.next()).val()));
                                    obj = 1;
                                }
                                if (obj == null) {
                                    element = element.select("option").first();
                                    if (element != null) {
                                        arrayList.add(HttpConnection.KeyVal.create(attr, element.val()));
                                    }
                                }
                            } else {
                                if (!"checkbox".equalsIgnoreCase(attr2)) {
                                    if (!"radio".equalsIgnoreCase(attr2)) {
                                        arrayList.add(HttpConnection.KeyVal.create(attr, element.val()));
                                    }
                                }
                                if (element.hasAttr("checked")) {
                                    arrayList.add(HttpConnection.KeyVal.create(attr, element.val().length() > 0 ? element.val() : DebugKt.DEBUG_PROPERTY_VALUE_ON));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public FormElement clone() {
        return (FormElement) super.clone();
    }
}
