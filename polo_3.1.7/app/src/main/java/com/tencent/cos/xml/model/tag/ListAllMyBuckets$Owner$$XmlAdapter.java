package com.tencent.cos.xml.model.tag;

import com.tencent.cos.xml.model.tag.ListAllMyBuckets;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class ListAllMyBuckets$Owner$$XmlAdapter implements IXmlAdapter<ListAllMyBuckets.Owner> {
    public HashMap<String, ChildElementBinder<ListAllMyBuckets.Owner>> childElementBinders = new HashMap<>();

    /* compiled from: ListAllMyBuckets$Owner$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements ChildElementBinder<ListAllMyBuckets.Owner> {
        public a(ListAllMyBuckets$Owner$$XmlAdapter listAllMyBuckets$Owner$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets.Owner owner) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            owner.id = xmlPullParser.getText();
        }
    }

    /* compiled from: ListAllMyBuckets$Owner$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements ChildElementBinder<ListAllMyBuckets.Owner> {
        public b(ListAllMyBuckets$Owner$$XmlAdapter listAllMyBuckets$Owner$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets.Owner owner) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            owner.disPlayName = xmlPullParser.getText();
        }
    }

    public ListAllMyBuckets$Owner$$XmlAdapter() {
        this.childElementBinders.put("ID", new a(this));
        this.childElementBinders.put("DisplayName", new b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public ListAllMyBuckets.Owner fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        ListAllMyBuckets.Owner owner = new ListAllMyBuckets.Owner();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<ListAllMyBuckets.Owner> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, owner);
                }
            } else if (eventType == 3 && "Owner".equalsIgnoreCase(xmlPullParser.getName())) {
                return owner;
            }
            eventType = xmlPullParser.next();
        }
        return owner;
    }

    public void toXml(XmlSerializer xmlSerializer, ListAllMyBuckets.Owner owner) throws IOException, XmlPullParserException {
        if (owner != null) {
            xmlSerializer.startTag("", "Owner");
            xmlSerializer.startTag("", "ID");
            xmlSerializer.text(String.valueOf(owner.id));
            xmlSerializer.endTag("", "ID");
            xmlSerializer.startTag("", "DisplayName");
            xmlSerializer.text(String.valueOf(owner.disPlayName));
            xmlSerializer.endTag("", "DisplayName");
            xmlSerializer.endTag("", "Owner");
        }
    }
}
