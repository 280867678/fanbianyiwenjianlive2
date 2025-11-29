package com.tencent.cos.xml.model.tag;

import com.lzy.okgo.model.HttpHeaders;
import com.tencent.cos.xml.model.tag.ListAllMyBuckets;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class ListAllMyBuckets$Bucket$$XmlAdapter implements IXmlAdapter<ListAllMyBuckets.Bucket> {
    public HashMap<String, ChildElementBinder<ListAllMyBuckets.Bucket>> childElementBinders = new HashMap<>();

    /* compiled from: ListAllMyBuckets$Bucket$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements ChildElementBinder<ListAllMyBuckets.Bucket> {
        public a(ListAllMyBuckets$Bucket$$XmlAdapter listAllMyBuckets$Bucket$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets.Bucket bucket) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucket.name = xmlPullParser.getText();
        }
    }

    /* compiled from: ListAllMyBuckets$Bucket$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements ChildElementBinder<ListAllMyBuckets.Bucket> {
        public b(ListAllMyBuckets$Bucket$$XmlAdapter listAllMyBuckets$Bucket$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets.Bucket bucket) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucket.location = xmlPullParser.getText();
        }
    }

    /* compiled from: ListAllMyBuckets$Bucket$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class c implements ChildElementBinder<ListAllMyBuckets.Bucket> {
        public c(ListAllMyBuckets$Bucket$$XmlAdapter listAllMyBuckets$Bucket$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets.Bucket bucket) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucket.createDate = xmlPullParser.getText();
        }
    }

    /* compiled from: ListAllMyBuckets$Bucket$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class d implements ChildElementBinder<ListAllMyBuckets.Bucket> {
        public d(ListAllMyBuckets$Bucket$$XmlAdapter listAllMyBuckets$Bucket$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets.Bucket bucket) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucket.type = xmlPullParser.getText();
        }
    }

    public ListAllMyBuckets$Bucket$$XmlAdapter() {
        this.childElementBinders.put("Name", new a(this));
        this.childElementBinders.put(HttpHeaders.HEAD_KEY_LOCATION, new b(this));
        this.childElementBinders.put("CreationDate", new c(this));
        this.childElementBinders.put("Type", new d(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public ListAllMyBuckets.Bucket fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        ListAllMyBuckets.Bucket bucket = new ListAllMyBuckets.Bucket();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<ListAllMyBuckets.Bucket> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, bucket);
                }
            } else if (eventType == 3 && "Bucket".equalsIgnoreCase(xmlPullParser.getName())) {
                return bucket;
            }
            eventType = xmlPullParser.next();
        }
        return bucket;
    }

    public void toXml(XmlSerializer xmlSerializer, ListAllMyBuckets.Bucket bucket) throws IOException, XmlPullParserException {
        if (bucket != null) {
            xmlSerializer.startTag("", "Bucket");
            xmlSerializer.startTag("", "Name");
            xmlSerializer.text(String.valueOf(bucket.name));
            xmlSerializer.endTag("", "Name");
            xmlSerializer.startTag("", HttpHeaders.HEAD_KEY_LOCATION);
            xmlSerializer.text(String.valueOf(bucket.location));
            xmlSerializer.endTag("", HttpHeaders.HEAD_KEY_LOCATION);
            xmlSerializer.startTag("", "CreationDate");
            xmlSerializer.text(String.valueOf(bucket.createDate));
            xmlSerializer.endTag("", "CreationDate");
            xmlSerializer.startTag("", "Type");
            xmlSerializer.text(String.valueOf(bucket.type));
            xmlSerializer.endTag("", "Type");
            xmlSerializer.endTag("", "Bucket");
        }
    }
}
