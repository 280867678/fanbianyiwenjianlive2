package com.tencent.cos.xml.transfer;

import android.util.Xml;
import com.tencent.cos.xml.model.tag.AccessControlPolicy;
import com.tencent.cos.xml.model.tag.CORSConfiguration;
import com.tencent.cos.xml.model.tag.CopyObject;
import com.tencent.cos.xml.model.tag.CopyPart;
import com.tencent.cos.xml.model.tag.DeleteResult;
import com.tencent.cos.xml.model.tag.LifecycleConfiguration;
import com.tencent.cos.xml.model.tag.ListAllMyBuckets;
import com.tencent.cos.xml.model.tag.ListBucket;
import com.tencent.cos.xml.model.tag.ListBucketVersions;
import com.tencent.cos.xml.model.tag.ListMultipartUploads;
import com.tencent.cos.xml.model.tag.LocationConstraint;
import com.tencent.cos.xml.model.tag.ReplicationConfiguration;
import com.tencent.cos.xml.model.tag.VersioningConfiguration;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class XmlParser extends XmlSlimParser {
    public static void parseListAllMyBucketsResult(InputStream inputStream, ListAllMyBuckets listAllMyBuckets) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        ListAllMyBuckets.Bucket bucket = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType != 0) {
                switch (eventType) {
                    case 2:
                        String name = newPullParser.getName();
                        if (!name.equalsIgnoreCase("Owner")) {
                            if (!name.equalsIgnoreCase("ID")) {
                                if (!name.equalsIgnoreCase("DisplayName")) {
                                    if (!name.equalsIgnoreCase("Buckets")) {
                                        if (!name.equalsIgnoreCase("Bucket")) {
                                            if (!name.equalsIgnoreCase("Name")) {
                                                if (name.equalsIgnoreCase("Location")) {
                                                    newPullParser.next();
                                                    bucket.location = newPullParser.getText();
                                                    break;
                                                } else if (!name.equalsIgnoreCase("CreationDate")) {
                                                    break;
                                                } else {
                                                    newPullParser.next();
                                                    bucket.createDate = newPullParser.getText();
                                                    continue;
                                                }
                                            } else {
                                                newPullParser.next();
                                                bucket.name = newPullParser.getText();
                                                break;
                                            }
                                        } else {
                                            bucket = new ListAllMyBuckets.Bucket();
                                            break;
                                        }
                                    } else {
                                        listAllMyBuckets.buckets = new ArrayList();
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    listAllMyBuckets.owner.disPlayName = newPullParser.getText();
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                listAllMyBuckets.owner.f18781id = newPullParser.getText();
                                break;
                            }
                        } else {
                            listAllMyBuckets.owner = new ListAllMyBuckets.Owner();
                            break;
                        }
                    case 3:
                        if (newPullParser.getName().equalsIgnoreCase("Bucket")) {
                            listAllMyBuckets.buckets.add(bucket);
                            bucket = null;
                            break;
                        } else {
                            continue;
                        }
                }
            }
        }
    }

    public static void parseListBucketResult(InputStream inputStream, ListBucket listBucket) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        listBucket.contentsList = new ArrayList();
        listBucket.commonPrefixesList = new ArrayList();
        ListBucket.Contents contents = null;
        ListBucket.Owner owner = null;
        ListBucket.CommonPrefixes commonPrefixes = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Name")) {
                        if (!name.equalsIgnoreCase("Encoding-Type")) {
                            if (!name.equalsIgnoreCase("Marker")) {
                                if (!name.equalsIgnoreCase("MaxKeys")) {
                                    if (!name.equalsIgnoreCase("Delimiter")) {
                                        if (!name.equalsIgnoreCase("NextMarker")) {
                                            if (!name.equalsIgnoreCase("IsTruncated")) {
                                                if (!name.equalsIgnoreCase("Prefix")) {
                                                    if (!name.equalsIgnoreCase("Contents")) {
                                                        if (!name.equalsIgnoreCase("Key")) {
                                                            if (!name.equalsIgnoreCase("LastModified")) {
                                                                if (!name.equalsIgnoreCase("ETag")) {
                                                                    if (!name.equalsIgnoreCase("Size")) {
                                                                        if (!name.equalsIgnoreCase("StorageClass")) {
                                                                            if (!name.equalsIgnoreCase("Owner")) {
                                                                                if (!name.equalsIgnoreCase("ID")) {
                                                                                    if (name.equalsIgnoreCase("CommonPrefixes")) {
                                                                                        commonPrefixes = new ListBucket.CommonPrefixes();
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    newPullParser.next();
                                                                                    owner.f18782id = newPullParser.getText();
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                owner = new ListBucket.Owner();
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            newPullParser.next();
                                                                            contents.storageClass = newPullParser.getText();
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        newPullParser.next();
                                                                        contents.size = Long.parseLong(newPullParser.getText());
                                                                        break;
                                                                    }
                                                                } else {
                                                                    newPullParser.next();
                                                                    contents.eTag = newPullParser.getText();
                                                                    break;
                                                                }
                                                            } else {
                                                                newPullParser.next();
                                                                contents.lastModified = newPullParser.getText();
                                                                break;
                                                            }
                                                        } else {
                                                            newPullParser.next();
                                                            contents.key = newPullParser.getText();
                                                            break;
                                                        }
                                                    } else {
                                                        contents = new ListBucket.Contents();
                                                        break;
                                                    }
                                                } else {
                                                    newPullParser.next();
                                                    if (commonPrefixes == null) {
                                                        listBucket.prefix = newPullParser.getText();
                                                        break;
                                                    } else {
                                                        commonPrefixes.prefix = newPullParser.getText();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                newPullParser.next();
                                                listBucket.isTruncated = Boolean.parseBoolean(newPullParser.getText());
                                                break;
                                            }
                                        } else {
                                            newPullParser.next();
                                            listBucket.nextMarker = newPullParser.getText();
                                            break;
                                        }
                                    } else {
                                        newPullParser.next();
                                        listBucket.delimiter = newPullParser.getText();
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    listBucket.maxKeys = Integer.parseInt(newPullParser.getText());
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                listBucket.marker = newPullParser.getText();
                                break;
                            }
                        } else {
                            newPullParser.next();
                            listBucket.encodingType = newPullParser.getText();
                            break;
                        }
                    } else {
                        newPullParser.next();
                        listBucket.name = newPullParser.getText();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Contents")) {
                        if (!name2.equalsIgnoreCase("Owner")) {
                            if (name2.equalsIgnoreCase("CommonPrefixes")) {
                                listBucket.commonPrefixesList.add(commonPrefixes);
                                commonPrefixes = null;
                                break;
                            } else {
                                break;
                            }
                        } else {
                            contents.owner = owner;
                            owner = null;
                            break;
                        }
                    } else {
                        listBucket.contentsList.add(contents);
                        contents = null;
                        break;
                    }
            }
        }
    }

    public static void parseAccessControlPolicy(InputStream inputStream, AccessControlPolicy accessControlPolicy) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        accessControlPolicy.accessControlList = new AccessControlPolicy.AccessControlList();
        accessControlPolicy.accessControlList.grants = new ArrayList();
        AccessControlPolicy.Owner owner = null;
        AccessControlPolicy.Grant grant = null;
        AccessControlPolicy.Grantee grantee = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Owner")) {
                        if (!name.equalsIgnoreCase("ID")) {
                            if (!name.equalsIgnoreCase("DisplayName")) {
                                if (!name.equalsIgnoreCase("Grant")) {
                                    if (!name.equalsIgnoreCase("Grantee")) {
                                        if (name.equalsIgnoreCase("Permission")) {
                                            newPullParser.next();
                                            grant.permission = newPullParser.getText();
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        grantee = new AccessControlPolicy.Grantee();
                                        break;
                                    }
                                } else {
                                    grant = new AccessControlPolicy.Grant();
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                if (owner == null) {
                                    if (grantee != null) {
                                        grantee.displayName = newPullParser.getText();
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    owner.displayName = newPullParser.getText();
                                    break;
                                }
                            }
                        } else {
                            newPullParser.next();
                            if (owner == null) {
                                if (grantee != null) {
                                    grantee.f18777id = newPullParser.getText();
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                owner.f18778id = newPullParser.getText();
                                break;
                            }
                        }
                    } else {
                        owner = new AccessControlPolicy.Owner();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Owner")) {
                        if (!name2.equalsIgnoreCase("Grant")) {
                            if (name2.equalsIgnoreCase("Grantee")) {
                                grant.grantee = grantee;
                                grantee = null;
                                break;
                            } else {
                                break;
                            }
                        } else {
                            accessControlPolicy.accessControlList.grants.add(grant);
                            grant = null;
                            break;
                        }
                    } else {
                        accessControlPolicy.owner = owner;
                        owner = null;
                        break;
                    }
            }
        }
    }

    public static void parseCORSConfiguration(InputStream inputStream, CORSConfiguration cORSConfiguration) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        cORSConfiguration.corsRules = new ArrayList();
        CORSConfiguration.CORSRule cORSRule = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("CORSRule")) {
                        if (!name.equalsIgnoreCase("ID")) {
                            if (!name.equalsIgnoreCase("AllowedOrigin")) {
                                if (!name.equalsIgnoreCase("AllowedMethod")) {
                                    if (!name.equalsIgnoreCase("AllowedHeader")) {
                                        if (!name.equalsIgnoreCase("ExposeHeader")) {
                                            if (name.equalsIgnoreCase("MaxAgeSeconds")) {
                                                newPullParser.next();
                                                cORSRule.maxAgeSeconds = Integer.parseInt(newPullParser.getText());
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            newPullParser.next();
                                            if (cORSRule.exposeHeader == null) {
                                                cORSRule.exposeHeader = new ArrayList();
                                            }
                                            cORSRule.exposeHeader.add(newPullParser.getText());
                                            break;
                                        }
                                    } else {
                                        newPullParser.next();
                                        if (cORSRule.allowedHeader == null) {
                                            cORSRule.allowedHeader = new ArrayList();
                                        }
                                        cORSRule.allowedHeader.add(newPullParser.getText());
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    if (cORSRule.allowedMethod == null) {
                                        cORSRule.allowedMethod = new ArrayList();
                                    }
                                    cORSRule.allowedMethod.add(newPullParser.getText());
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                cORSRule.allowedOrigin = newPullParser.getText();
                                break;
                            }
                        } else {
                            newPullParser.next();
                            cORSRule.f18779id = newPullParser.getText();
                            break;
                        }
                    } else {
                        cORSRule = new CORSConfiguration.CORSRule();
                        break;
                    }
                case 3:
                    if (newPullParser.getName().equalsIgnoreCase("CORSRule")) {
                        cORSConfiguration.corsRules.add(cORSRule);
                        cORSRule = null;
                        break;
                    } else {
                        break;
                    }
            }
        }
    }

    public static void parseReplicationConfiguration(InputStream inputStream, ReplicationConfiguration replicationConfiguration) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        replicationConfiguration.rules = new ArrayList();
        ReplicationConfiguration.Rule rule = null;
        ReplicationConfiguration.Destination destination = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Role")) {
                        if (!name.equalsIgnoreCase("Rule")) {
                            if (!name.equalsIgnoreCase("Status")) {
                                if (!name.equalsIgnoreCase("ID")) {
                                    if (!name.equalsIgnoreCase("Prefix")) {
                                        if (!name.equalsIgnoreCase("Destination")) {
                                            if (!name.equalsIgnoreCase("Bucket")) {
                                                if (name.equalsIgnoreCase("StorageClass")) {
                                                    newPullParser.next();
                                                    destination.storageClass = newPullParser.getText();
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                newPullParser.next();
                                                destination.bucket = newPullParser.getText();
                                                break;
                                            }
                                        } else {
                                            destination = new ReplicationConfiguration.Destination();
                                            break;
                                        }
                                    } else {
                                        newPullParser.next();
                                        rule.prefix = newPullParser.getText();
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    rule.f18787id = newPullParser.getText();
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                rule.status = newPullParser.getText();
                                break;
                            }
                        } else {
                            rule = new ReplicationConfiguration.Rule();
                            break;
                        }
                    } else {
                        newPullParser.next();
                        replicationConfiguration.role = newPullParser.getText();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Rule")) {
                        if (name2.equalsIgnoreCase("Destination")) {
                            rule.destination = destination;
                            destination = null;
                            break;
                        } else {
                            break;
                        }
                    } else {
                        replicationConfiguration.rules.add(rule);
                        rule = null;
                        break;
                    }
            }
        }
    }

    public static void parseVersioningConfiguration(InputStream inputStream, VersioningConfiguration versioningConfiguration) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2 && newPullParser.getName().equalsIgnoreCase("Status")) {
                newPullParser.next();
                versioningConfiguration.status = newPullParser.getText();
            }
        }
    }

    public static void parseLifecycleConfiguration(InputStream inputStream, LifecycleConfiguration lifecycleConfiguration) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        lifecycleConfiguration.rules = new ArrayList();
        LifecycleConfiguration.Rule rule = null;
        LifecycleConfiguration.Filter filter = null;
        LifecycleConfiguration.Transition transition = null;
        LifecycleConfiguration.NoncurrentVersionExpiration noncurrentVersionExpiration = null;
        LifecycleConfiguration.NoncurrentVersionTransition noncurrentVersionTransition = null;
        LifecycleConfiguration.Expiration expiration = null;
        LifecycleConfiguration.AbortIncompleteMultiUpload abortIncompleteMultiUpload = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Rule")) {
                        if (!name.equalsIgnoreCase("ID")) {
                            if (!name.equalsIgnoreCase("Filter")) {
                                if (!name.equalsIgnoreCase("Prefix")) {
                                    if (!name.equalsIgnoreCase("Status")) {
                                        if (!name.equalsIgnoreCase("Transition")) {
                                            if (!name.equalsIgnoreCase("Expiration")) {
                                                if (!name.equalsIgnoreCase("Days")) {
                                                    if (!name.equalsIgnoreCase(HttpConstants.Header.DATE)) {
                                                        if (!name.equalsIgnoreCase("ExpiredObjectDeleteMarker")) {
                                                            if (!name.equalsIgnoreCase("AbortIncompleteMultipartUpload")) {
                                                                if (!name.equalsIgnoreCase("DaysAfterInitiation")) {
                                                                    if (!name.equalsIgnoreCase("NoncurrentVersionExpiration")) {
                                                                        if (!name.equalsIgnoreCase("NoncurrentVersionTransition")) {
                                                                            if (!name.equalsIgnoreCase("NoncurrentDays")) {
                                                                                if (name.equalsIgnoreCase("StorageClass")) {
                                                                                    newPullParser.next();
                                                                                    if (transition == null) {
                                                                                        if (noncurrentVersionTransition != null) {
                                                                                            noncurrentVersionTransition.storageClass = newPullParser.getText();
                                                                                            break;
                                                                                        } else {
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        transition.storageClass = newPullParser.getText();
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                newPullParser.next();
                                                                                if (noncurrentVersionExpiration == null) {
                                                                                    if (noncurrentVersionTransition != null) {
                                                                                        noncurrentVersionTransition.noncurrentDays = Integer.parseInt(newPullParser.getText());
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    noncurrentVersionExpiration.noncurrentDays = Integer.parseInt(newPullParser.getText());
                                                                                    break;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            noncurrentVersionTransition = new LifecycleConfiguration.NoncurrentVersionTransition();
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        noncurrentVersionExpiration = new LifecycleConfiguration.NoncurrentVersionExpiration();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    newPullParser.next();
                                                                    abortIncompleteMultiUpload.daysAfterInitiation = Integer.parseInt(newPullParser.getText());
                                                                    break;
                                                                }
                                                            } else {
                                                                abortIncompleteMultiUpload = new LifecycleConfiguration.AbortIncompleteMultiUpload();
                                                                break;
                                                            }
                                                        } else {
                                                            newPullParser.next();
                                                            expiration.expiredObjectDeleteMarker = newPullParser.getText();
                                                            break;
                                                        }
                                                    } else {
                                                        newPullParser.next();
                                                        if (transition == null) {
                                                            if (expiration != null) {
                                                                expiration.date = newPullParser.getText();
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        } else {
                                                            transition.date = newPullParser.getText();
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    newPullParser.next();
                                                    if (transition == null) {
                                                        if (rule.expiration != null) {
                                                            expiration.days = Integer.parseInt(newPullParser.getText());
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    } else {
                                                        transition.days = Integer.parseInt(newPullParser.getText());
                                                        break;
                                                    }
                                                }
                                            } else {
                                                expiration = new LifecycleConfiguration.Expiration();
                                                break;
                                            }
                                        } else {
                                            transition = new LifecycleConfiguration.Transition();
                                            break;
                                        }
                                    } else {
                                        newPullParser.next();
                                        rule.status = newPullParser.getText();
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    filter.prefix = newPullParser.getText();
                                    break;
                                }
                            } else {
                                filter = new LifecycleConfiguration.Filter();
                                break;
                            }
                        } else {
                            newPullParser.next();
                            rule.f18780id = newPullParser.getText();
                            break;
                        }
                    } else {
                        rule = new LifecycleConfiguration.Rule();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Rule")) {
                        if (!name2.equalsIgnoreCase("Filter")) {
                            if (!name2.equalsIgnoreCase("Transition")) {
                                if (!name2.equalsIgnoreCase("NoncurrentVersionExpiration")) {
                                    if (!name2.equalsIgnoreCase("NoncurrentVersionTransition")) {
                                        if (!name2.equalsIgnoreCase("Expiration")) {
                                            if (name2.equalsIgnoreCase("AbortIncompleteMultipartUpload")) {
                                                rule.abortIncompleteMultiUpload = abortIncompleteMultiUpload;
                                                abortIncompleteMultiUpload = null;
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            rule.expiration = expiration;
                                            expiration = null;
                                            break;
                                        }
                                    } else {
                                        rule.noncurrentVersionTransition = noncurrentVersionTransition;
                                        noncurrentVersionTransition = null;
                                        break;
                                    }
                                } else {
                                    rule.noncurrentVersionExpiration = noncurrentVersionExpiration;
                                    noncurrentVersionExpiration = null;
                                    break;
                                }
                            } else {
                                rule.transition = transition;
                                transition = null;
                                break;
                            }
                        } else {
                            rule.filter = filter;
                            filter = null;
                            break;
                        }
                    } else {
                        lifecycleConfiguration.rules.add(rule);
                        rule = null;
                        break;
                    }
            }
        }
    }

    public static void parseLocationConstraint(InputStream inputStream, LocationConstraint locationConstraint) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2 && newPullParser.getName().equalsIgnoreCase("LocationConstraint")) {
                newPullParser.next();
                locationConstraint.location = newPullParser.getText();
            }
        }
    }

    public static void parseListMultipartUploadsResult(InputStream inputStream, ListMultipartUploads listMultipartUploads) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        listMultipartUploads.uploads = new ArrayList();
        listMultipartUploads.commonPrefixes = new ArrayList();
        ListMultipartUploads.Upload upload = null;
        ListMultipartUploads.CommonPrefixes commonPrefixes = null;
        ListMultipartUploads.Owner owner = null;
        ListMultipartUploads.Initiator initiator = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Bucket")) {
                        if (!name.equalsIgnoreCase("Encoding-Type")) {
                            if (!name.equalsIgnoreCase("KeyMarker")) {
                                if (!name.equalsIgnoreCase("UploadIdMarker")) {
                                    if (!name.equalsIgnoreCase("NextKeyMarker")) {
                                        if (!name.equalsIgnoreCase("NextUploadIdMarker")) {
                                            if (!name.equalsIgnoreCase("MaxUploads")) {
                                                if (!name.equalsIgnoreCase("IsTruncated")) {
                                                    if (!name.equalsIgnoreCase("Prefix")) {
                                                        if (!name.equalsIgnoreCase("Delimiter")) {
                                                            if (!name.equalsIgnoreCase("Upload")) {
                                                                if (!name.equalsIgnoreCase("Key")) {
                                                                    if (!name.equalsIgnoreCase("UploadID")) {
                                                                        if (!name.equalsIgnoreCase("StorageClass")) {
                                                                            if (!name.equalsIgnoreCase("Initiator")) {
                                                                                if (!name.equalsIgnoreCase("UIN")) {
                                                                                    if (!name.equalsIgnoreCase("Owner")) {
                                                                                        if (!name.equalsIgnoreCase("UID")) {
                                                                                            if (!name.equalsIgnoreCase("ID")) {
                                                                                                if (!name.equalsIgnoreCase("DisplayName")) {
                                                                                                    if (!name.equalsIgnoreCase("Initiated")) {
                                                                                                        if (name.equalsIgnoreCase("CommonPrefixs")) {
                                                                                                            commonPrefixes = new ListMultipartUploads.CommonPrefixes();
                                                                                                            break;
                                                                                                        } else {
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        newPullParser.next();
                                                                                                        upload.initiated = newPullParser.getText();
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    newPullParser.next();
                                                                                                    if (owner == null) {
                                                                                                        if (initiator != null) {
                                                                                                            initiator.displayName = newPullParser.getText();
                                                                                                            break;
                                                                                                        } else {
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        owner.displayName = newPullParser.getText();
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                newPullParser.next();
                                                                                                if (owner == null) {
                                                                                                    if (initiator != null) {
                                                                                                        initiator.f18783id = newPullParser.getText();
                                                                                                        break;
                                                                                                    } else {
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    owner.f18784id = newPullParser.getText();
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            newPullParser.next();
                                                                                            if (owner != null) {
                                                                                                owner.uid = newPullParser.getText();
                                                                                                break;
                                                                                            } else {
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        owner = new ListMultipartUploads.Owner();
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    newPullParser.next();
                                                                                    if (initiator != null) {
                                                                                        initiator.uin = newPullParser.getText();
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                initiator = new ListMultipartUploads.Initiator();
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            newPullParser.next();
                                                                            upload.storageClass = newPullParser.getText();
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        newPullParser.next();
                                                                        upload.uploadID = newPullParser.getText();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    newPullParser.next();
                                                                    upload.key = newPullParser.getText();
                                                                    break;
                                                                }
                                                            } else {
                                                                upload = new ListMultipartUploads.Upload();
                                                                break;
                                                            }
                                                        } else {
                                                            newPullParser.next();
                                                            listMultipartUploads.delimiter = newPullParser.getText();
                                                            break;
                                                        }
                                                    } else {
                                                        newPullParser.next();
                                                        if (commonPrefixes == null) {
                                                            listMultipartUploads.prefix = newPullParser.getText();
                                                            break;
                                                        } else {
                                                            commonPrefixes.prefix = newPullParser.getText();
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    newPullParser.next();
                                                    listMultipartUploads.isTruncated = Boolean.parseBoolean(newPullParser.getText());
                                                    break;
                                                }
                                            } else {
                                                newPullParser.next();
                                                listMultipartUploads.maxUploads = newPullParser.getText();
                                                break;
                                            }
                                        } else {
                                            newPullParser.next();
                                            listMultipartUploads.nextUploadIdMarker = newPullParser.getText();
                                            break;
                                        }
                                    } else {
                                        newPullParser.next();
                                        listMultipartUploads.nextKeyMarker = newPullParser.getText();
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    listMultipartUploads.uploadIdMarker = newPullParser.getText();
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                listMultipartUploads.keyMarker = newPullParser.getText();
                                break;
                            }
                        } else {
                            newPullParser.next();
                            listMultipartUploads.encodingType = newPullParser.getText();
                            break;
                        }
                    } else {
                        newPullParser.next();
                        listMultipartUploads.bucket = newPullParser.getText();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Upload")) {
                        if (!name2.equalsIgnoreCase("CommonPrefixs")) {
                            if (!name2.equalsIgnoreCase("Owner")) {
                                if (name2.equalsIgnoreCase("Initiator")) {
                                    upload.initiator = initiator;
                                    initiator = null;
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                upload.owner = owner;
                                owner = null;
                                break;
                            }
                        } else {
                            listMultipartUploads.commonPrefixes.add(commonPrefixes);
                            commonPrefixes = null;
                            break;
                        }
                    } else {
                        listMultipartUploads.uploads.add(upload);
                        upload = null;
                        break;
                    }
            }
        }
    }

    public static void parseDeleteResult(InputStream inputStream, DeleteResult deleteResult) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        deleteResult.errorList = new ArrayList();
        deleteResult.deletedList = new ArrayList();
        DeleteResult.Deleted deleted = null;
        DeleteResult.Error error = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Deleted")) {
                        if (!name.equalsIgnoreCase("Error")) {
                            if (!name.equalsIgnoreCase("Key")) {
                                if (!name.equalsIgnoreCase("VersionId")) {
                                    if (!name.equalsIgnoreCase("DeleteMarker")) {
                                        if (!name.equalsIgnoreCase("DeleteMarkerVersionId")) {
                                            if (name.equalsIgnoreCase("Message")) {
                                                newPullParser.next();
                                                error.message = newPullParser.getText();
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            newPullParser.next();
                                            deleted.deleteMarkerVersionId = newPullParser.getText();
                                            break;
                                        }
                                    } else {
                                        newPullParser.next();
                                        deleted.deleteMarker = Boolean.parseBoolean(newPullParser.getText());
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    if (deleted == null) {
                                        if (error != null) {
                                            error.versionId = newPullParser.getText();
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        deleted.versionId = newPullParser.getText();
                                        break;
                                    }
                                }
                            } else {
                                newPullParser.next();
                                if (deleted == null) {
                                    if (error != null) {
                                        error.key = newPullParser.getText();
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    deleted.key = newPullParser.getText();
                                    break;
                                }
                            }
                        } else {
                            error = new DeleteResult.Error();
                            break;
                        }
                    } else {
                        deleted = new DeleteResult.Deleted();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Deleted")) {
                        if (name2.equalsIgnoreCase("CosError")) {
                            deleteResult.errorList.add(error);
                            error = null;
                            break;
                        } else {
                            break;
                        }
                    } else {
                        deleteResult.deletedList.add(deleted);
                        deleted = null;
                        break;
                    }
            }
        }
    }

    public static void parseCopyObjectResult(InputStream inputStream, CopyObject copyObject) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2) {
                String name = newPullParser.getName();
                if (name.equalsIgnoreCase("ETag")) {
                    newPullParser.next();
                    copyObject.eTag = newPullParser.getText();
                } else if (name.equalsIgnoreCase("LastModified")) {
                    newPullParser.next();
                    copyObject.lastModified = newPullParser.getText();
                }
            }
        }
    }

    public static void parseCopyPartResult(InputStream inputStream, CopyPart copyPart) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2) {
                String name = newPullParser.getName();
                if (name.equalsIgnoreCase("ETag")) {
                    newPullParser.next();
                    copyPart.eTag = newPullParser.getText();
                } else if (name.equalsIgnoreCase("LastModified")) {
                    newPullParser.next();
                    copyPart.lastModified = newPullParser.getText();
                }
            }
        }
    }

    public static void parseListBucketVersions(InputStream inputStream, ListBucketVersions listBucketVersions) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        listBucketVersions.objectVersionList = new ArrayList();
        ListBucketVersions.Version version = null;
        ListBucketVersions.Owner owner = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Name")) {
                        if (!name.equalsIgnoreCase("Prefix")) {
                            if (!name.equalsIgnoreCase("KeyMarker")) {
                                if (!name.equalsIgnoreCase("VersionIdMarker")) {
                                    if (!name.equalsIgnoreCase("MaxKeys")) {
                                        if (!name.equalsIgnoreCase("IsTruncated")) {
                                            if (!name.equalsIgnoreCase("NextKeyMarker")) {
                                                if (!name.equalsIgnoreCase("NextVersionIdMarker")) {
                                                    if (!name.equalsIgnoreCase("DeleteMarker")) {
                                                        if (!name.equalsIgnoreCase("Version")) {
                                                            if (!name.equalsIgnoreCase("Key")) {
                                                                if (!name.equalsIgnoreCase("VersionId")) {
                                                                    if (!name.equalsIgnoreCase("IsLatest")) {
                                                                        if (!name.equalsIgnoreCase("LastModified")) {
                                                                            if (!name.equalsIgnoreCase("Owner")) {
                                                                                if (!name.equalsIgnoreCase("UID")) {
                                                                                    if (!name.equalsIgnoreCase("ETag")) {
                                                                                        if (!name.equalsIgnoreCase("Size")) {
                                                                                            if (name.equalsIgnoreCase("StorageClass")) {
                                                                                                newPullParser.next();
                                                                                                version.storageClass = newPullParser.getText();
                                                                                                break;
                                                                                            } else {
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            newPullParser.next();
                                                                                            version.size = Long.parseLong(newPullParser.getText());
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        newPullParser.next();
                                                                                        version.eTag = newPullParser.getText();
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    newPullParser.next();
                                                                                    owner.uid = newPullParser.getText();
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                owner = new ListBucketVersions.Owner();
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            newPullParser.next();
                                                                            version.lastModified = newPullParser.getText();
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        newPullParser.next();
                                                                        version.isLatest = Boolean.parseBoolean(newPullParser.getText());
                                                                        break;
                                                                    }
                                                                } else {
                                                                    newPullParser.next();
                                                                    version.versionId = newPullParser.getText();
                                                                    break;
                                                                }
                                                            } else {
                                                                newPullParser.next();
                                                                version.key = newPullParser.getText();
                                                                break;
                                                            }
                                                        } else {
                                                            version = new ListBucketVersions.Version();
                                                            break;
                                                        }
                                                    } else {
                                                        version = new ListBucketVersions.DeleteMarker();
                                                        break;
                                                    }
                                                } else {
                                                    newPullParser.next();
                                                    listBucketVersions.nextVersionIdMarker = newPullParser.getText();
                                                    break;
                                                }
                                            } else {
                                                newPullParser.next();
                                                listBucketVersions.nextKeyMarker = newPullParser.getText();
                                                break;
                                            }
                                        } else {
                                            newPullParser.next();
                                            listBucketVersions.isTruncated = Boolean.parseBoolean(newPullParser.getText());
                                            break;
                                        }
                                    } else {
                                        newPullParser.next();
                                        listBucketVersions.maxKeys = Long.parseLong(newPullParser.getText());
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    listBucketVersions.versionIdMarker = newPullParser.getText();
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                listBucketVersions.keyMarker = newPullParser.getText();
                                break;
                            }
                        } else {
                            newPullParser.next();
                            listBucketVersions.prefix = newPullParser.getText();
                            break;
                        }
                    } else {
                        newPullParser.next();
                        listBucketVersions.name = newPullParser.getText();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Owner")) {
                        if (!name2.equalsIgnoreCase("DeleteMarker")) {
                            if (name2.equalsIgnoreCase("Version")) {
                                listBucketVersions.objectVersionList.add(version);
                                version = null;
                                break;
                            } else {
                                break;
                            }
                        } else {
                            listBucketVersions.objectVersionList.add(version);
                            version = null;
                            break;
                        }
                    } else {
                        version.owner = owner;
                        owner = null;
                        break;
                    }
            }
        }
    }
}
