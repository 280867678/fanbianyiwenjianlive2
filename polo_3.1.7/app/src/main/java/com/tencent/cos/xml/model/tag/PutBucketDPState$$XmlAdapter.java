package com.tencent.cos.xml.model.tag;

import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import com.tencent.qcloud.qcloudxml.core.QCloudXml;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class PutBucketDPState$$XmlAdapter implements IXmlAdapter<PutBucketDPState> {
    public HashMap<String, ChildElementBinder<PutBucketDPState>> childElementBinders = new HashMap<>();

    /* compiled from: PutBucketDPState$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements ChildElementBinder<PutBucketDPState> {
        public a(PutBucketDPState$$XmlAdapter putBucketDPState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PutBucketDPState putBucketDPState) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            putBucketDPState.RequestId = xmlPullParser.getText();
        }
    }

    /* compiled from: PutBucketDPState$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements ChildElementBinder<PutBucketDPState> {
        public b(PutBucketDPState$$XmlAdapter putBucketDPState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PutBucketDPState putBucketDPState) throws IOException, XmlPullParserException {
            putBucketDPState.DocBucket = (BucketDocumentPreviewState) QCloudXml.fromXml(xmlPullParser, BucketDocumentPreviewState.class);
        }
    }

    public PutBucketDPState$$XmlAdapter() {
        this.childElementBinders.put("RequestId", new a(this));
        this.childElementBinders.put("DocBucket", new b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public PutBucketDPState fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        PutBucketDPState putBucketDPState = new PutBucketDPState();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<PutBucketDPState> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, putBucketDPState);
                }
            } else if (eventType == 3 && "Response".equalsIgnoreCase(xmlPullParser.getName())) {
                return putBucketDPState;
            }
            eventType = xmlPullParser.next();
        }
        return putBucketDPState;
    }

    public void toXml(XmlSerializer xmlSerializer, PutBucketDPState putBucketDPState) throws IOException, XmlPullParserException {
        if (putBucketDPState != null) {
            xmlSerializer.startTag("", "Response");
            xmlSerializer.startTag("", "RequestId");
            xmlSerializer.text(String.valueOf(putBucketDPState.RequestId));
            xmlSerializer.endTag("", "RequestId");
            BucketDocumentPreviewState bucketDocumentPreviewState = putBucketDPState.DocBucket;
            if (bucketDocumentPreviewState != null) {
                QCloudXml.toXml(xmlSerializer, bucketDocumentPreviewState);
            }
            xmlSerializer.endTag("", "Response");
        }
    }
}
