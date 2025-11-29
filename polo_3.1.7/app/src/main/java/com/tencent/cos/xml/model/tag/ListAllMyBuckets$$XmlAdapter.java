package com.tencent.cos.xml.model.tag;

import com.tencent.cos.xml.model.tag.ListAllMyBuckets;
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
public class ListAllMyBuckets$$XmlAdapter implements IXmlAdapter<ListAllMyBuckets> {
    public HashMap<String, ChildElementBinder<ListAllMyBuckets>> childElementBinders = new HashMap<>();

    /* compiled from: ListAllMyBuckets$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements ChildElementBinder<ListAllMyBuckets> {
        public a(ListAllMyBuckets$$XmlAdapter listAllMyBuckets$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets listAllMyBuckets) throws IOException, XmlPullParserException {
            listAllMyBuckets.owner = (ListAllMyBuckets.Owner) QCloudXml.fromXml(xmlPullParser, ListAllMyBuckets.Owner.class);
        }
    }

    /* compiled from: ListAllMyBuckets$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements ChildElementBinder<ListAllMyBuckets> {
        public b(ListAllMyBuckets$$XmlAdapter listAllMyBuckets$$XmlAdapter) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ListAllMyBuckets listAllMyBuckets) throws IOException, XmlPullParserException {
            if (listAllMyBuckets.buckets == null) {
                listAllMyBuckets.buckets = new ArrayList();
            }
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    listAllMyBuckets.buckets.add(QCloudXml.fromXml(xmlPullParser, ListAllMyBuckets.Bucket.class));
                } else if (eventType == 3 && "Buckets".equalsIgnoreCase(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        }
    }

    public ListAllMyBuckets$$XmlAdapter() {
        this.childElementBinders.put("Owner", new a(this));
        this.childElementBinders.put("Buckets", new b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public ListAllMyBuckets fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        ListAllMyBuckets listAllMyBuckets = new ListAllMyBuckets();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<ListAllMyBuckets> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, listAllMyBuckets);
                }
            } else if (eventType == 3 && "ListAllMyBucketsResult".equalsIgnoreCase(xmlPullParser.getName())) {
                return listAllMyBuckets;
            }
            eventType = xmlPullParser.next();
        }
        return listAllMyBuckets;
    }

    public void toXml(XmlSerializer xmlSerializer, ListAllMyBuckets listAllMyBuckets) throws IOException, XmlPullParserException {
        if (listAllMyBuckets != null) {
            xmlSerializer.startTag("", "ListAllMyBucketsResult");
            ListAllMyBuckets.Owner owner = listAllMyBuckets.owner;
            if (owner != null) {
                QCloudXml.toXml(xmlSerializer, owner);
            }
            xmlSerializer.startTag("", "Buckets");
            if (listAllMyBuckets.buckets != null) {
                for (int i2 = 0; i2 < listAllMyBuckets.buckets.size(); i2++) {
                    QCloudXml.toXml(xmlSerializer, listAllMyBuckets.buckets.get(i2));
                }
            }
            xmlSerializer.endTag("", "Buckets");
            xmlSerializer.endTag("", "ListAllMyBucketsResult");
        }
    }
}
