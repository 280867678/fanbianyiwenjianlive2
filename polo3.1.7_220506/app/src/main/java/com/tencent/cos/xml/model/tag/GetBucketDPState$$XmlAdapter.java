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
public class GetBucketDPState$$XmlAdapter implements IXmlAdapter<GetBucketDPState> {
    public HashMap<String, ChildElementBinder<GetBucketDPState>> childElementBinders = new HashMap<>();

    /* compiled from: GetBucketDPState$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.GetBucketDPState$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3333a implements ChildElementBinder<GetBucketDPState> {
        public C3333a(GetBucketDPState$$XmlAdapter getBucketDPState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, GetBucketDPState getBucketDPState) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            getBucketDPState.RequestId = xmlPullParser.getText();
        }
    }

    /* compiled from: GetBucketDPState$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.GetBucketDPState$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3334b implements ChildElementBinder<GetBucketDPState> {
        public C3334b(GetBucketDPState$$XmlAdapter getBucketDPState$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, GetBucketDPState getBucketDPState) throws IOException, XmlPullParserException {
            getBucketDPState.DocBucketList = (BucketDocumentPreviewState) QCloudXml.fromXml(xmlPullParser, BucketDocumentPreviewState.class);
        }
    }

    public GetBucketDPState$$XmlAdapter() {
        this.childElementBinders.put("RequestId", new C3333a(this));
        this.childElementBinders.put("DocBucketList", new C3334b(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public GetBucketDPState fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        GetBucketDPState getBucketDPState = new GetBucketDPState();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<GetBucketDPState> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, getBucketDPState);
                }
            } else if (eventType == 3 && "Response".equalsIgnoreCase(xmlPullParser.getName())) {
                return getBucketDPState;
            }
            eventType = xmlPullParser.next();
        }
        return getBucketDPState;
    }

    public void toXml(XmlSerializer xmlSerializer, GetBucketDPState getBucketDPState) throws IOException, XmlPullParserException {
        if (getBucketDPState != null) {
            xmlSerializer.startTag("", "Response");
            xmlSerializer.startTag("", "RequestId");
            xmlSerializer.text(String.valueOf(getBucketDPState.RequestId));
            xmlSerializer.endTag("", "RequestId");
            BucketDocumentPreviewState bucketDocumentPreviewState = getBucketDPState.DocBucketList;
            if (bucketDocumentPreviewState != null) {
                QCloudXml.toXml(xmlSerializer, bucketDocumentPreviewState);
            }
            xmlSerializer.endTag("", "Response");
        }
    }
}
