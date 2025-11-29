package com.tencent.cos.xml.model.bucket;

import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.tag.WebsiteConfiguration;
import com.tencent.cos.xml.transfer.XmlBuilder;
import com.tencent.qcloud.core.http.RequestBodySerializer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public class PutBucketWebsiteRequest extends BucketRequest {
    public WebsiteConfiguration websiteConfiguration = new WebsiteConfiguration();

    public PutBucketWebsiteRequest(String str) {
        super(str);
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "PUT";
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public Map<String, String> getQueryString() {
        this.queryParameters.put("website", null);
        return super.getQueryString();
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public RequestBodySerializer getRequestBody() throws CosXmlClientException {
        try {
            return RequestBodySerializer.string("application/xml", XmlBuilder.buildWebsiteConfiguration(this.websiteConfiguration));
        } catch (IOException e2) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e2);
        } catch (XmlPullParserException e3) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e3);
        }
    }

    public void setErrorDocument(String str) {
        if (str != null) {
            WebsiteConfiguration websiteConfiguration = this.websiteConfiguration;
            if (websiteConfiguration.errorDocument == null) {
                websiteConfiguration.errorDocument = new WebsiteConfiguration.ErrorDocument();
            }
            this.websiteConfiguration.errorDocument.key = str;
        }
    }

    public void setIndexDocument(String str) {
        if (str != null) {
            WebsiteConfiguration websiteConfiguration = this.websiteConfiguration;
            if (websiteConfiguration.indexDocument == null) {
                websiteConfiguration.indexDocument = new WebsiteConfiguration.IndexDocument();
            }
            this.websiteConfiguration.indexDocument.suffix = str;
        }
    }

    public void setRedirectAllRequestTo(String str) {
        if (str != null) {
            WebsiteConfiguration websiteConfiguration = this.websiteConfiguration;
            if (websiteConfiguration.redirectAllRequestTo == null) {
                websiteConfiguration.redirectAllRequestTo = new WebsiteConfiguration.RedirectAllRequestTo();
            }
            this.websiteConfiguration.redirectAllRequestTo.protocol = str;
        }
    }

    public void setRoutingRules(List<WebsiteConfiguration.RoutingRule> list) {
        if (list != null && list.size() > 0) {
            WebsiteConfiguration websiteConfiguration = this.websiteConfiguration;
            if (websiteConfiguration.routingRules == null) {
                websiteConfiguration.routingRules = new ArrayList();
            }
            for (WebsiteConfiguration.RoutingRule routingRule : list) {
                this.websiteConfiguration.routingRules.add(routingRule);
            }
        }
    }
}
