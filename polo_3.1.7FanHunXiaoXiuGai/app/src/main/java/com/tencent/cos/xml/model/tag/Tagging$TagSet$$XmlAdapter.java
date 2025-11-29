package com.tencent.cos.xml.model.tag;

import com.tencent.cos.xml.model.tag.Tagging;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import com.tencent.qcloud.qcloudxml.core.QCloudXml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class Tagging$TagSet$$XmlAdapter implements IXmlAdapter<Tagging.TagSet> {
    public HashMap<String, ChildElementBinder<Tagging.TagSet>> childElementBinders = new HashMap<>();

    /* compiled from: Tagging$TagSet$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.Tagging$TagSet$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3352a implements ChildElementBinder<Tagging.TagSet> {
        public C3352a(Tagging$TagSet$$XmlAdapter tagging$TagSet$$XmlAdapter) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, Tagging.TagSet tagSet) throws IOException, XmlPullParserException {
            if (tagSet.tags == null) {
                tagSet.tags = new ArrayList();
            }
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    tagSet.tags.add(QCloudXml.fromXml(xmlPullParser, Tagging.Tag.class));
                } else if (eventType == 3 && "Tags".equalsIgnoreCase(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        }
    }

    public Tagging$TagSet$$XmlAdapter() {
        this.childElementBinders.put("Tags", new C3352a(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public Tagging.TagSet fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        Tagging.TagSet tagSet = new Tagging.TagSet();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<Tagging.TagSet> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, tagSet);
                }
            } else if (eventType == 3 && "TagSet".equalsIgnoreCase(xmlPullParser.getName())) {
                return tagSet;
            }
            eventType = xmlPullParser.next();
        }
        return tagSet;
    }

    public void toXml(XmlSerializer xmlSerializer, Tagging.TagSet tagSet) throws IOException, XmlPullParserException {
        if (tagSet != null) {
            xmlSerializer.startTag("", "TagSet");
            if (tagSet.tags != null) {
                for (int i = 0; i < tagSet.tags.size(); i++) {
                    QCloudXml.toXml(xmlSerializer, tagSet.tags.get(i));
                }
            }
            xmlSerializer.endTag("", "TagSet");
        }
    }
}
