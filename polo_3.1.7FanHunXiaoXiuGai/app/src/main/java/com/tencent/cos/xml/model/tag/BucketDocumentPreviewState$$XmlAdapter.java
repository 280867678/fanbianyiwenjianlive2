package com.tencent.cos.xml.model.tag;

import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class BucketDocumentPreviewState$$XmlAdapter implements IXmlAdapter<BucketDocumentPreviewState> {
    public HashMap<String, ChildElementBinder<BucketDocumentPreviewState>> childElementBinders = new HashMap<>();

    /* compiled from: BucketDocumentPreviewState$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.BucketDocumentPreviewState$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3329a implements ChildElementBinder<BucketDocumentPreviewState> {
        public C3329a(BucketDocumentPreviewState$$XmlAdapter bucketDocumentPreviewState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, BucketDocumentPreviewState bucketDocumentPreviewState) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucketDocumentPreviewState.Name = xmlPullParser.getText();
        }
    }

    /* compiled from: BucketDocumentPreviewState$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.BucketDocumentPreviewState$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3330b implements ChildElementBinder<BucketDocumentPreviewState> {
        public C3330b(BucketDocumentPreviewState$$XmlAdapter bucketDocumentPreviewState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, BucketDocumentPreviewState bucketDocumentPreviewState) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucketDocumentPreviewState.CreateTime = xmlPullParser.getText();
        }
    }

    /* compiled from: BucketDocumentPreviewState$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.BucketDocumentPreviewState$$XmlAdapter$c */
    /* loaded from: classes2.dex */
    public class C3331c implements ChildElementBinder<BucketDocumentPreviewState> {
        public C3331c(BucketDocumentPreviewState$$XmlAdapter bucketDocumentPreviewState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, BucketDocumentPreviewState bucketDocumentPreviewState) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucketDocumentPreviewState.Region = xmlPullParser.getText();
        }
    }

    /* compiled from: BucketDocumentPreviewState$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.BucketDocumentPreviewState$$XmlAdapter$d */
    /* loaded from: classes2.dex */
    public class C3332d implements ChildElementBinder<BucketDocumentPreviewState> {
        public C3332d(BucketDocumentPreviewState$$XmlAdapter bucketDocumentPreviewState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, BucketDocumentPreviewState bucketDocumentPreviewState) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            bucketDocumentPreviewState.BucketId = xmlPullParser.getText();
        }
    }

    public BucketDocumentPreviewState$$XmlAdapter() {
        this.childElementBinders.put("Name", new C3329a(this));
        this.childElementBinders.put("CreateTime", new C3330b(this));
        this.childElementBinders.put("Region", new C3331c(this));
        this.childElementBinders.put("BucketId", new C3332d(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public BucketDocumentPreviewState fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        BucketDocumentPreviewState bucketDocumentPreviewState = new BucketDocumentPreviewState();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<BucketDocumentPreviewState> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, bucketDocumentPreviewState);
                }
            } else if (eventType == 3 && "BucketDocumentPreviewState".equalsIgnoreCase(xmlPullParser.getName())) {
                return bucketDocumentPreviewState;
            }
            eventType = xmlPullParser.next();
        }
        return bucketDocumentPreviewState;
    }

    public void toXml(XmlSerializer xmlSerializer, BucketDocumentPreviewState bucketDocumentPreviewState) throws IOException, XmlPullParserException {
        if (bucketDocumentPreviewState != null) {
            xmlSerializer.startTag("", "BucketDocumentPreviewState");
            xmlSerializer.startTag("", "Name");
            xmlSerializer.text(String.valueOf(bucketDocumentPreviewState.Name));
            xmlSerializer.endTag("", "Name");
            xmlSerializer.startTag("", "CreateTime");
            xmlSerializer.text(String.valueOf(bucketDocumentPreviewState.CreateTime));
            xmlSerializer.endTag("", "CreateTime");
            xmlSerializer.startTag("", "Region");
            xmlSerializer.text(String.valueOf(bucketDocumentPreviewState.Region));
            xmlSerializer.endTag("", "Region");
            xmlSerializer.startTag("", "BucketId");
            xmlSerializer.text(String.valueOf(bucketDocumentPreviewState.BucketId));
            xmlSerializer.endTag("", "BucketId");
            xmlSerializer.endTag("", "BucketDocumentPreviewState");
        }
    }
}
