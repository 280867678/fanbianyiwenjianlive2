package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p092s3.internal.Constants;
import com.amazonaws.services.p092s3.internal.XmlWriter;
import com.amazonaws.services.p092s3.model.AccessControlList;
import com.amazonaws.services.p092s3.model.CanonicalGrantee;
import com.amazonaws.services.p092s3.model.EmailAddressGrantee;
import com.amazonaws.services.p092s3.model.Grant;
import com.amazonaws.services.p092s3.model.Grantee;
import com.amazonaws.services.p092s3.model.GroupGrantee;
import com.amazonaws.services.p092s3.model.Owner;
import javax.xml.XMLConstants;

/* renamed from: com.amazonaws.services.s3.model.transform.AclXmlFactory */
/* loaded from: classes2.dex */
public class AclXmlFactory {
    /* renamed from: a */
    public byte[] m62362a(AccessControlList accessControlList) throws AmazonClientException {
        Owner owner = accessControlList.getOwner();
        if (owner != null) {
            XmlWriter xmlWriter = new XmlWriter();
            xmlWriter.m63232a("AccessControlPolicy", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
            xmlWriter.m63234a("Owner");
            if (owner.getId() != null) {
                xmlWriter.m63234a("ID").m63228b(owner.getId()).m63235a();
            }
            if (owner.getDisplayName() != null) {
                xmlWriter.m63234a("DisplayName").m63228b(owner.getDisplayName()).m63235a();
            }
            xmlWriter.m63235a();
            xmlWriter.m63234a("AccessControlList");
            for (Grant grant : accessControlList.getGrants()) {
                xmlWriter.m63234a("Grant");
                m62359a(grant.m62890a(), xmlWriter);
                xmlWriter.m63234a("Permission").m63228b(grant.m62889b().toString()).m63235a();
                xmlWriter.m63235a();
            }
            xmlWriter.m63235a();
            xmlWriter.m63235a();
            return xmlWriter.m63229b();
        }
        throw new AmazonClientException("Invalid AccessControlList: missing an S3Owner");
    }

    /* renamed from: a */
    protected XmlWriter m62359a(Grantee grantee, XmlWriter xmlWriter) throws AmazonClientException {
        if (grantee instanceof CanonicalGrantee) {
            return m62361a((CanonicalGrantee) grantee, xmlWriter);
        }
        if (grantee instanceof EmailAddressGrantee) {
            return m62360a((EmailAddressGrantee) grantee, xmlWriter);
        }
        if (grantee instanceof GroupGrantee) {
            return m62358a((GroupGrantee) grantee, xmlWriter);
        }
        throw new AmazonClientException("Unknown Grantee type: " + grantee.getClass().getName());
    }

    /* renamed from: a */
    protected XmlWriter m62361a(CanonicalGrantee canonicalGrantee, XmlWriter xmlWriter) {
        xmlWriter.m63230a("Grantee", new String[]{"xmlns:xsi", "xsi:type"}, new String[]{XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "CanonicalUser"});
        xmlWriter.m63234a("ID").m63228b(canonicalGrantee.getIdentifier()).m63235a();
        xmlWriter.m63235a();
        return xmlWriter;
    }

    /* renamed from: a */
    protected XmlWriter m62360a(EmailAddressGrantee emailAddressGrantee, XmlWriter xmlWriter) {
        xmlWriter.m63230a("Grantee", new String[]{"xmlns:xsi", "xsi:type"}, new String[]{XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "AmazonCustomerByEmail"});
        xmlWriter.m63234a("EmailAddress").m63228b(emailAddressGrantee.getIdentifier()).m63235a();
        xmlWriter.m63235a();
        return xmlWriter;
    }

    /* renamed from: a */
    protected XmlWriter m62358a(GroupGrantee groupGrantee, XmlWriter xmlWriter) {
        xmlWriter.m63230a("Grantee", new String[]{"xmlns:xsi", "xsi:type"}, new String[]{XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "Group"});
        xmlWriter.m63234a("URI").m63228b(groupGrantee.getIdentifier()).m63235a();
        xmlWriter.m63235a();
        return xmlWriter;
    }
}
