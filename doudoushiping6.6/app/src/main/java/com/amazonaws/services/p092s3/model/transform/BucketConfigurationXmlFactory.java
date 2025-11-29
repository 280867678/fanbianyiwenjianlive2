package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.services.p092s3.internal.Constants;
import com.amazonaws.services.p092s3.internal.ServiceUtils;
import com.amazonaws.services.p092s3.internal.XmlWriter;
import com.amazonaws.services.p092s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.p092s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.p092s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.p092s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketNotificationConfiguration;
import com.amazonaws.services.p092s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.p092s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.p092s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.p092s3.model.CORSRule;
import com.amazonaws.services.p092s3.model.CloudFunctionConfiguration;
import com.amazonaws.services.p092s3.model.Filter;
import com.amazonaws.services.p092s3.model.FilterRule;
import com.amazonaws.services.p092s3.model.LambdaConfiguration;
import com.amazonaws.services.p092s3.model.NotificationConfiguration;
import com.amazonaws.services.p092s3.model.QueueConfiguration;
import com.amazonaws.services.p092s3.model.RedirectRule;
import com.amazonaws.services.p092s3.model.ReplicationDestinationConfig;
import com.amazonaws.services.p092s3.model.ReplicationRule;
import com.amazonaws.services.p092s3.model.RoutingRule;
import com.amazonaws.services.p092s3.model.RoutingRuleCondition;
import com.amazonaws.services.p092s3.model.S3KeyFilter;
import com.amazonaws.services.p092s3.model.Tag;
import com.amazonaws.services.p092s3.model.TagSet;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsAndOperator;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsExportDestination;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsFilter;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsFilterPredicate;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsPredicateVisitor;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsPrefixPredicate;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsS3BucketDestination;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsTagPredicate;
import com.amazonaws.services.p092s3.model.analytics.StorageClassAnalysis;
import com.amazonaws.services.p092s3.model.analytics.StorageClassAnalysisDataExport;
import com.amazonaws.services.p092s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.p092s3.model.inventory.InventoryDestination;
import com.amazonaws.services.p092s3.model.inventory.InventoryFilter;
import com.amazonaws.services.p092s3.model.inventory.InventoryFilterPredicate;
import com.amazonaws.services.p092s3.model.inventory.InventoryPrefixPredicate;
import com.amazonaws.services.p092s3.model.inventory.InventoryS3BucketDestination;
import com.amazonaws.services.p092s3.model.inventory.InventorySchedule;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleAndOperator;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleFilter;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleFilterPredicate;
import com.amazonaws.services.p092s3.model.lifecycle.LifecyclePredicateVisitor;
import com.amazonaws.services.p092s3.model.lifecycle.LifecyclePrefixPredicate;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleTagPredicate;
import com.amazonaws.services.p092s3.model.metrics.MetricsAndOperator;
import com.amazonaws.services.p092s3.model.metrics.MetricsConfiguration;
import com.amazonaws.services.p092s3.model.metrics.MetricsFilter;
import com.amazonaws.services.p092s3.model.metrics.MetricsFilterPredicate;
import com.amazonaws.services.p092s3.model.metrics.MetricsPredicateVisitor;
import com.amazonaws.services.p092s3.model.metrics.MetricsPrefixPredicate;
import com.amazonaws.services.p092s3.model.metrics.MetricsTagPredicate;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.xml.XMLConstants;

/* renamed from: com.amazonaws.services.s3.model.transform.BucketConfigurationXmlFactory */
/* loaded from: classes2.dex */
public class BucketConfigurationXmlFactory {
    /* renamed from: a */
    public byte[] m62328a(BucketVersioningConfiguration bucketVersioningConfiguration) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("VersioningConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        xmlWriter.m63234a("Status").m63228b(bucketVersioningConfiguration.getStatus()).m63235a();
        Boolean isMfaDeleteEnabled = bucketVersioningConfiguration.isMfaDeleteEnabled();
        if (isMfaDeleteEnabled != null) {
            if (isMfaDeleteEnabled.booleanValue()) {
                xmlWriter.m63234a("MfaDelete").m63228b("Enabled").m63235a();
            } else {
                xmlWriter.m63234a("MfaDelete").m63228b(BucketLifecycleConfiguration.DISABLED).m63235a();
            }
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public byte[] m62336a(BucketAccelerateConfiguration bucketAccelerateConfiguration) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("AccelerateConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        xmlWriter.m63234a("Status").m63228b(bucketAccelerateConfiguration.m62962a()).m63235a();
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public byte[] m62332a(BucketLoggingConfiguration bucketLoggingConfiguration) {
        bucketLoggingConfiguration.getLogFilePrefix();
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("BucketLoggingStatus", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        if (bucketLoggingConfiguration.isLoggingEnabled()) {
            xmlWriter.m63234a("LoggingEnabled");
            xmlWriter.m63234a("TargetBucket").m63228b(bucketLoggingConfiguration.getDestinationBucketName()).m63235a();
            xmlWriter.m63234a("TargetPrefix").m63228b(bucketLoggingConfiguration.getLogFilePrefix()).m63235a();
            xmlWriter.m63235a();
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public byte[] m62331a(BucketNotificationConfiguration bucketNotificationConfiguration) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("NotificationConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        for (Map.Entry<String, NotificationConfiguration> entry : bucketNotificationConfiguration.getConfigurations().entrySet()) {
            String key = entry.getKey();
            NotificationConfiguration value = entry.getValue();
            if (value instanceof BucketNotificationConfiguration.TopicConfiguration) {
                xmlWriter.m63234a("TopicConfiguration");
                xmlWriter.m63234a("Id").m63228b(key).m63235a();
                xmlWriter.m63234a("Topic").m63228b(((BucketNotificationConfiguration.TopicConfiguration) value).getTopicARN()).m63235a();
                m62355a(xmlWriter, value);
                xmlWriter.m63235a();
            } else if (value instanceof QueueConfiguration) {
                xmlWriter.m63234a("QueueConfiguration");
                xmlWriter.m63234a("Id").m63228b(key).m63235a();
                xmlWriter.m63234a("Queue").m63228b(((QueueConfiguration) value).getQueueARN()).m63235a();
                m62355a(xmlWriter, value);
                xmlWriter.m63235a();
            } else if (value instanceof CloudFunctionConfiguration) {
                xmlWriter.m63234a("CloudFunctionConfiguration");
                xmlWriter.m63234a("Id").m63228b(key).m63235a();
                CloudFunctionConfiguration cloudFunctionConfiguration = (CloudFunctionConfiguration) value;
                xmlWriter.m63234a("InvocationRole").m63228b(cloudFunctionConfiguration.getInvocationRoleARN()).m63235a();
                xmlWriter.m63234a("CloudFunction").m63228b(cloudFunctionConfiguration.getCloudFunctionARN()).m63235a();
                m62355a(xmlWriter, value);
                xmlWriter.m63235a();
            } else if (value instanceof LambdaConfiguration) {
                xmlWriter.m63234a("CloudFunctionConfiguration");
                xmlWriter.m63234a("Id").m63228b(key).m63235a();
                xmlWriter.m63234a("CloudFunction").m63228b(((LambdaConfiguration) value).getFunctionARN()).m63235a();
                m62355a(xmlWriter, value);
                xmlWriter.m63235a();
            }
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    private void m62355a(XmlWriter xmlWriter, NotificationConfiguration notificationConfiguration) {
        for (String str : notificationConfiguration.getEvents()) {
            xmlWriter.m63234a("Event").m63228b(str).m63235a();
        }
        Filter filter = notificationConfiguration.getFilter();
        if (filter != null) {
            m62326a(filter);
            xmlWriter.m63234a("Filter");
            if (filter.getS3KeyFilter() != null) {
                m62325a(filter.getS3KeyFilter());
                xmlWriter.m63234a("S3Key");
                for (FilterRule filterRule : filter.getS3KeyFilter().getFilterRules()) {
                    xmlWriter.m63234a("FilterRule");
                    xmlWriter.m63234a("Name").m63228b(filterRule.getName()).m63235a();
                    xmlWriter.m63234a("Value").m63228b(filterRule.getValue()).m63235a();
                    xmlWriter.m63235a();
                }
                xmlWriter.m63235a();
            }
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62326a(Filter filter) {
        if (filter.getS3KeyFilter() == null) {
            throw new AmazonClientException("Cannot have a Filter without any criteria");
        }
    }

    /* renamed from: a */
    private void m62325a(S3KeyFilter s3KeyFilter) {
        if (m62318a(s3KeyFilter.getFilterRules())) {
            throw new AmazonClientException("Cannot have an S3KeyFilter without any filter rules");
        }
    }

    /* renamed from: a */
    public byte[] m62330a(BucketReplicationConfiguration bucketReplicationConfiguration) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63234a("ReplicationConfiguration");
        Map<String, ReplicationRule> rules = bucketReplicationConfiguration.getRules();
        xmlWriter.m63234a("Role").m63228b(bucketReplicationConfiguration.getRoleARN()).m63235a();
        for (Map.Entry<String, ReplicationRule> entry : rules.entrySet()) {
            ReplicationRule value = entry.getValue();
            xmlWriter.m63234a("Rule");
            xmlWriter.m63234a("ID").m63228b(entry.getKey()).m63235a();
            xmlWriter.m63234a("Prefix").m63228b(value.m62591a()).m63235a();
            xmlWriter.m63234a("Status").m63228b(value.m62587b()).m63235a();
            ReplicationDestinationConfig c = value.m62583c();
            xmlWriter.m63234a("Destination");
            xmlWriter.m63234a("Bucket").m63228b(c.m62599a()).m63235a();
            if (c.m62596b() != null) {
                xmlWriter.m63234a("StorageClass").m63228b(c.m62596b()).m63235a();
            }
            xmlWriter.m63235a();
            xmlWriter.m63235a();
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public byte[] m62327a(BucketWebsiteConfiguration bucketWebsiteConfiguration) {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("WebsiteConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        if (bucketWebsiteConfiguration.getIndexDocumentSuffix() != null) {
            XmlWriter a = xmlWriter.m63234a("IndexDocument");
            a.m63234a("Suffix").m63228b(bucketWebsiteConfiguration.getIndexDocumentSuffix()).m63235a();
            a.m63235a();
        }
        if (bucketWebsiteConfiguration.getErrorDocument() != null) {
            XmlWriter a2 = xmlWriter.m63234a("ErrorDocument");
            a2.m63234a("Key").m63228b(bucketWebsiteConfiguration.getErrorDocument()).m63235a();
            a2.m63235a();
        }
        RedirectRule redirectAllRequestsTo = bucketWebsiteConfiguration.getRedirectAllRequestsTo();
        if (redirectAllRequestsTo != null) {
            XmlWriter a3 = xmlWriter.m63234a("RedirectAllRequestsTo");
            if (redirectAllRequestsTo.m62615a() != null) {
                xmlWriter.m63234a("Protocol").m63228b(redirectAllRequestsTo.m62615a()).m63235a();
            }
            if (redirectAllRequestsTo.m62613b() != null) {
                xmlWriter.m63234a("HostName").m63228b(redirectAllRequestsTo.m62613b()).m63235a();
            }
            if (redirectAllRequestsTo.m62611c() != null) {
                xmlWriter.m63234a("ReplaceKeyPrefixWith").m63228b(redirectAllRequestsTo.m62611c()).m63235a();
            }
            if (redirectAllRequestsTo.m62609d() != null) {
                xmlWriter.m63234a("ReplaceKeyWith").m63228b(redirectAllRequestsTo.m62609d()).m63235a();
            }
            a3.m63235a();
        }
        if (bucketWebsiteConfiguration.getRoutingRules() != null && bucketWebsiteConfiguration.getRoutingRules().size() > 0) {
            XmlWriter a4 = xmlWriter.m63234a("RoutingRules");
            for (RoutingRule routingRule : bucketWebsiteConfiguration.getRoutingRules()) {
                m62354a(a4, routingRule);
            }
            a4.m63235a();
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public byte[] m62333a(BucketLifecycleConfiguration bucketLifecycleConfiguration) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63234a("LifecycleConfiguration");
        for (BucketLifecycleConfiguration.Rule rule : bucketLifecycleConfiguration.getRules()) {
            m62357a(xmlWriter, rule);
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public byte[] m62335a(BucketCrossOriginConfiguration bucketCrossOriginConfiguration) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("CORSConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        for (CORSRule cORSRule : bucketCrossOriginConfiguration.getRules()) {
            m62356a(xmlWriter, cORSRule);
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    private void m62357a(XmlWriter xmlWriter, BucketLifecycleConfiguration.Rule rule) {
        xmlWriter.m63234a("Rule");
        if (rule.getId() != null) {
            xmlWriter.m63234a("ID").m63228b(rule.getId()).m63235a();
        }
        m62317b(xmlWriter, rule);
        xmlWriter.m63234a("Status").m63228b(rule.getStatus()).m63235a();
        m62343a(xmlWriter, rule.getFilter());
        m62337a(xmlWriter, rule.getTransitions());
        m62316b(xmlWriter, rule.getNoncurrentVersionTransitions());
        if (m62334a(rule)) {
            xmlWriter.m63234a("Expiration");
            if (rule.getExpirationInDays() != -1) {
                XmlWriter a = xmlWriter.m63234a("Days");
                a.m63228b("" + rule.getExpirationInDays()).m63235a();
            }
            if (rule.getExpirationDate() != null) {
                xmlWriter.m63234a("Date").m63228b(ServiceUtils.m63246a(rule.getExpirationDate())).m63235a();
            }
            if (rule.isExpiredObjectDeleteMarker()) {
                xmlWriter.m63234a("ExpiredObjectDeleteMarker").m63228b("true").m63235a();
            }
            xmlWriter.m63235a();
        }
        if (rule.getNoncurrentVersionExpirationInDays() != -1) {
            xmlWriter.m63234a("NoncurrentVersionExpiration");
            xmlWriter.m63234a("NoncurrentDays").m63228b(Integer.toString(rule.getNoncurrentVersionExpirationInDays())).m63235a();
            xmlWriter.m63235a();
        }
        if (rule.getAbortIncompleteMultipartUpload() != null) {
            xmlWriter.m63234a("AbortIncompleteMultipartUpload");
            xmlWriter.m63234a("DaysAfterInitiation").m63228b(Integer.toString(rule.getAbortIncompleteMultipartUpload().getDaysAfterInitiation())).m63235a();
            xmlWriter.m63235a();
        }
        xmlWriter.m63235a();
    }

    /* renamed from: a */
    private void m62337a(XmlWriter xmlWriter, List<BucketLifecycleConfiguration.Transition> list) {
        if (!(list == null || list.isEmpty())) {
            for (BucketLifecycleConfiguration.Transition transition : list) {
                if (transition != null) {
                    xmlWriter.m63234a("Transition");
                    if (transition.getDate() != null) {
                        xmlWriter.m63234a("Date");
                        xmlWriter.m63228b(ServiceUtils.m63246a(transition.getDate()));
                        xmlWriter.m63235a();
                    }
                    if (transition.getDays() != -1) {
                        xmlWriter.m63234a("Days");
                        xmlWriter.m63228b(Integer.toString(transition.getDays()));
                        xmlWriter.m63235a();
                    }
                    xmlWriter.m63234a("StorageClass");
                    xmlWriter.m63228b(transition.getStorageClass().toString());
                    xmlWriter.m63235a();
                    xmlWriter.m63235a();
                }
            }
        }
    }

    /* renamed from: b */
    private void m62316b(XmlWriter xmlWriter, List<BucketLifecycleConfiguration.NoncurrentVersionTransition> list) {
        if (!(list == null || list.isEmpty())) {
            for (BucketLifecycleConfiguration.NoncurrentVersionTransition noncurrentVersionTransition : list) {
                if (noncurrentVersionTransition != null) {
                    xmlWriter.m63234a("NoncurrentVersionTransition");
                    if (noncurrentVersionTransition.getDays() != -1) {
                        xmlWriter.m63234a("NoncurrentDays");
                        xmlWriter.m63228b(Integer.toString(noncurrentVersionTransition.getDays()));
                        xmlWriter.m63235a();
                    }
                    xmlWriter.m63234a("StorageClass");
                    xmlWriter.m63228b(noncurrentVersionTransition.getStorageClass().toString());
                    xmlWriter.m63235a();
                    xmlWriter.m63235a();
                }
            }
        }
    }

    /* renamed from: a */
    private void m62343a(XmlWriter xmlWriter, LifecycleFilter lifecycleFilter) {
        if (lifecycleFilter != null) {
            xmlWriter.m63234a("Filter");
            m62342a(xmlWriter, lifecycleFilter.getPredicate());
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62342a(XmlWriter xmlWriter, LifecycleFilterPredicate lifecycleFilterPredicate) {
        if (lifecycleFilterPredicate != null) {
            lifecycleFilterPredicate.accept(new LifecyclePredicateVisitorImpl(xmlWriter));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.amazonaws.services.s3.model.transform.BucketConfigurationXmlFactory$LifecyclePredicateVisitorImpl */
    /* loaded from: classes2.dex */
    public class LifecyclePredicateVisitorImpl implements LifecyclePredicateVisitor {

        /* renamed from: b */
        private final XmlWriter f8886b;

        public LifecyclePredicateVisitorImpl(XmlWriter xmlWriter) {
            this.f8886b = xmlWriter;
        }

        @Override // com.amazonaws.services.p092s3.model.lifecycle.LifecyclePredicateVisitor
        /* renamed from: a */
        public void mo62310a(LifecyclePrefixPredicate lifecyclePrefixPredicate) {
            BucketConfigurationXmlFactory.this.m62339a(this.f8886b, lifecyclePrefixPredicate.getPrefix());
        }

        @Override // com.amazonaws.services.p092s3.model.lifecycle.LifecyclePredicateVisitor
        /* renamed from: a */
        public void mo62309a(LifecycleTagPredicate lifecycleTagPredicate) {
            BucketConfigurationXmlFactory.this.m62353a(this.f8886b, lifecycleTagPredicate.getTag());
        }

        @Override // com.amazonaws.services.p092s3.model.lifecycle.LifecyclePredicateVisitor
        /* renamed from: a */
        public void mo62311a(LifecycleAndOperator lifecycleAndOperator) {
            this.f8886b.m63234a("And");
            for (LifecycleFilterPredicate lifecycleFilterPredicate : lifecycleAndOperator.getOperands()) {
                lifecycleFilterPredicate.accept(this);
            }
            this.f8886b.m63235a();
        }
    }

    /* renamed from: a */
    private boolean m62334a(BucketLifecycleConfiguration.Rule rule) {
        return (rule.getExpirationInDays() == -1 && rule.getExpirationDate() == null && !rule.isExpiredObjectDeleteMarker()) ? false : true;
    }

    /* renamed from: a */
    private void m62356a(XmlWriter xmlWriter, CORSRule cORSRule) {
        xmlWriter.m63234a("CORSRule");
        if (cORSRule.m62956a() != null) {
            xmlWriter.m63234a("ID").m63228b(cORSRule.m62956a()).m63235a();
        }
        if (cORSRule.m62945c() != null) {
            for (String str : cORSRule.m62945c()) {
                xmlWriter.m63234a("AllowedOrigin").m63228b(str).m63235a();
            }
        }
        if (cORSRule.m62950b() != null) {
            for (CORSRule.AllowedMethods allowedMethods : cORSRule.m62950b()) {
                xmlWriter.m63234a("AllowedMethod").m63228b(allowedMethods.toString()).m63235a();
            }
        }
        if (cORSRule.m62942d() != 0) {
            xmlWriter.m63234a("MaxAgeSeconds").m63228b(Integer.toString(cORSRule.m62942d())).m63235a();
        }
        if (cORSRule.m62940e() != null) {
            for (String str2 : cORSRule.m62940e()) {
                xmlWriter.m63234a("ExposeHeader").m63228b(str2).m63235a();
            }
        }
        if (cORSRule.m62938f() != null) {
            for (String str3 : cORSRule.m62938f()) {
                xmlWriter.m63234a("AllowedHeader").m63228b(str3).m63235a();
            }
        }
        xmlWriter.m63235a();
    }

    /* renamed from: a */
    private void m62354a(XmlWriter xmlWriter, RoutingRule routingRule) {
        xmlWriter.m63234a("RoutingRule");
        RoutingRuleCondition a = routingRule.m62545a();
        if (a != null) {
            xmlWriter.m63234a(JsonDocumentFields.f6150j);
            xmlWriter.m63234a("KeyPrefixEquals");
            if (a.m62539a() != null) {
                xmlWriter.m63228b(a.m62539a());
            }
            xmlWriter.m63235a();
            if (a.m62537b() != null) {
                xmlWriter.m63234a("HttpErrorCodeReturnedEquals ").m63228b(a.m62537b()).m63235a();
            }
            xmlWriter.m63235a();
        }
        xmlWriter.m63234a("Redirect");
        RedirectRule b = routingRule.m62542b();
        if (b != null) {
            if (b.m62615a() != null) {
                xmlWriter.m63234a("Protocol").m63228b(b.m62615a()).m63235a();
            }
            if (b.m62613b() != null) {
                xmlWriter.m63234a("HostName").m63228b(b.m62613b()).m63235a();
            }
            if (b.m62611c() != null) {
                xmlWriter.m63234a("ReplaceKeyPrefixWith").m63228b(b.m62611c()).m63235a();
            }
            if (b.m62609d() != null) {
                xmlWriter.m63234a("ReplaceKeyWith").m63228b(b.m62609d()).m63235a();
            }
            if (b.m62607e() != null) {
                xmlWriter.m63234a("HttpRedirectCode").m63228b(b.m62607e()).m63235a();
            }
        }
        xmlWriter.m63235a();
        xmlWriter.m63235a();
    }

    /* renamed from: a */
    public byte[] m62329a(BucketTaggingConfiguration bucketTaggingConfiguration) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63234a("Tagging");
        for (TagSet tagSet : bucketTaggingConfiguration.getAllTagSets()) {
            m62352a(xmlWriter, tagSet);
        }
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    public byte[] m62322a(InventoryConfiguration inventoryConfiguration) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("InventoryConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        xmlWriter.m63234a("Id").m63228b(inventoryConfiguration.getId()).m63235a();
        xmlWriter.m63234a("IsEnabled").m63228b(String.valueOf(inventoryConfiguration.isEnabled())).m63235a();
        xmlWriter.m63234a("IncludedObjectVersions").m63228b(inventoryConfiguration.getIncludedObjectVersions()).m63235a();
        m62347a(xmlWriter, inventoryConfiguration.getDestination());
        m62346a(xmlWriter, inventoryConfiguration.getInventoryFilter());
        m62344a(xmlWriter, inventoryConfiguration.getSchedule());
        m62315c(xmlWriter, inventoryConfiguration.getOptionalFields());
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    private void m62347a(XmlWriter xmlWriter, InventoryDestination inventoryDestination) {
        if (inventoryDestination != null) {
            xmlWriter.m63234a("Destination");
            InventoryS3BucketDestination s3BucketDestination = inventoryDestination.getS3BucketDestination();
            if (s3BucketDestination != null) {
                xmlWriter.m63234a("S3BucketDestination");
                m62338a(xmlWriter, "AccountId", s3BucketDestination.getAccountId());
                m62338a(xmlWriter, "Bucket", s3BucketDestination.getBucketArn());
                m62338a(xmlWriter, "Prefix", s3BucketDestination.getPrefix());
                m62338a(xmlWriter, "Format", s3BucketDestination.getFormat());
                xmlWriter.m63235a();
            }
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62346a(XmlWriter xmlWriter, InventoryFilter inventoryFilter) {
        if (inventoryFilter != null) {
            xmlWriter.m63234a("Filter");
            m62345a(xmlWriter, inventoryFilter.getPredicate());
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62345a(XmlWriter xmlWriter, InventoryFilterPredicate inventoryFilterPredicate) {
        if (inventoryFilterPredicate != null && (inventoryFilterPredicate instanceof InventoryPrefixPredicate)) {
            m62339a(xmlWriter, ((InventoryPrefixPredicate) inventoryFilterPredicate).getPrefix());
        }
    }

    /* renamed from: a */
    private void m62344a(XmlWriter xmlWriter, InventorySchedule inventorySchedule) {
        if (inventorySchedule != null) {
            xmlWriter.m63234a("Schedule");
            m62338a(xmlWriter, "Frequency", inventorySchedule.getFrequency());
            xmlWriter.m63235a();
        }
    }

    /* renamed from: c */
    private void m62315c(XmlWriter xmlWriter, List<String> list) {
        if (!m62318a(list)) {
            xmlWriter.m63234a("OptionalFields");
            for (String str : list) {
                xmlWriter.m63234a("Field").m63228b(str).m63235a();
            }
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62352a(XmlWriter xmlWriter, TagSet tagSet) {
        xmlWriter.m63234a("TagSet");
        for (String str : tagSet.m62410a().keySet()) {
            xmlWriter.m63234a("Tag");
            xmlWriter.m63234a("Key").m63228b(str).m63235a();
            xmlWriter.m63234a("Value").m63228b(tagSet.m62409a(str)).m63235a();
            xmlWriter.m63235a();
        }
        xmlWriter.m63235a();
    }

    /* renamed from: a */
    private boolean m62324a(TagSet tagSet) {
        return (tagSet == null || tagSet.m62410a() == null || tagSet.m62410a().size() <= 0) ? false : true;
    }

    /* renamed from: a */
    public byte[] m62323a(AnalyticsConfiguration analyticsConfiguration) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("AnalyticsConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        m62338a(xmlWriter, "Id", analyticsConfiguration.getId());
        m62350a(xmlWriter, analyticsConfiguration.getFilter());
        m62348a(xmlWriter, analyticsConfiguration.getStorageClassAnalysis());
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    private void m62350a(XmlWriter xmlWriter, AnalyticsFilter analyticsFilter) {
        if (analyticsFilter != null) {
            xmlWriter.m63234a("Filter");
            m62349a(xmlWriter, analyticsFilter.getPredicate());
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62349a(XmlWriter xmlWriter, AnalyticsFilterPredicate analyticsFilterPredicate) {
        if (analyticsFilterPredicate != null) {
            analyticsFilterPredicate.accept(new AnalyticsPredicateVisitorImpl(xmlWriter));
        }
    }

    /* renamed from: a */
    private void m62348a(XmlWriter xmlWriter, StorageClassAnalysis storageClassAnalysis) {
        if (storageClassAnalysis != null) {
            xmlWriter.m63234a("StorageClassAnalysis");
            if (storageClassAnalysis.getDataExport() != null) {
                StorageClassAnalysisDataExport dataExport = storageClassAnalysis.getDataExport();
                xmlWriter.m63234a("DataExport");
                m62338a(xmlWriter, "OutputSchemaVersion", dataExport.getOutputSchemaVersion());
                m62351a(xmlWriter, dataExport.getDestination());
                xmlWriter.m63235a();
            }
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62351a(XmlWriter xmlWriter, AnalyticsExportDestination analyticsExportDestination) {
        if (analyticsExportDestination != null) {
            xmlWriter.m63234a("Destination");
            if (analyticsExportDestination.getS3BucketDestination() != null) {
                xmlWriter.m63234a("S3BucketDestination");
                AnalyticsS3BucketDestination s3BucketDestination = analyticsExportDestination.getS3BucketDestination();
                m62338a(xmlWriter, "Format", s3BucketDestination.getFormat());
                m62338a(xmlWriter, "BucketAccountId", s3BucketDestination.getBucketAccountId());
                m62338a(xmlWriter, "Bucket", s3BucketDestination.getBucketArn());
                m62338a(xmlWriter, "Prefix", s3BucketDestination.getPrefix());
                xmlWriter.m63235a();
            }
            xmlWriter.m63235a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.amazonaws.services.s3.model.transform.BucketConfigurationXmlFactory$AnalyticsPredicateVisitorImpl */
    /* loaded from: classes2.dex */
    public class AnalyticsPredicateVisitorImpl implements AnalyticsPredicateVisitor {

        /* renamed from: b */
        private final XmlWriter f8884b;

        public AnalyticsPredicateVisitorImpl(XmlWriter xmlWriter) {
            this.f8884b = xmlWriter;
        }

        @Override // com.amazonaws.services.p092s3.model.analytics.AnalyticsPredicateVisitor
        /* renamed from: a */
        public void mo62313a(AnalyticsPrefixPredicate analyticsPrefixPredicate) {
            BucketConfigurationXmlFactory.this.m62339a(this.f8884b, analyticsPrefixPredicate.getPrefix());
        }

        @Override // com.amazonaws.services.p092s3.model.analytics.AnalyticsPredicateVisitor
        /* renamed from: a */
        public void mo62312a(AnalyticsTagPredicate analyticsTagPredicate) {
            BucketConfigurationXmlFactory.this.m62353a(this.f8884b, analyticsTagPredicate.getTag());
        }

        @Override // com.amazonaws.services.p092s3.model.analytics.AnalyticsPredicateVisitor
        /* renamed from: a */
        public void mo62314a(AnalyticsAndOperator analyticsAndOperator) {
            this.f8884b.m63234a("And");
            for (AnalyticsFilterPredicate analyticsFilterPredicate : analyticsAndOperator.getOperands()) {
                analyticsFilterPredicate.accept(this);
            }
            this.f8884b.m63235a();
        }
    }

    /* renamed from: a */
    public byte[] m62321a(MetricsConfiguration metricsConfiguration) throws AmazonClientException {
        XmlWriter xmlWriter = new XmlWriter();
        xmlWriter.m63232a("MetricsConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
        m62338a(xmlWriter, "Id", metricsConfiguration.getId());
        m62341a(xmlWriter, metricsConfiguration.getFilter());
        xmlWriter.m63235a();
        return xmlWriter.m63229b();
    }

    /* renamed from: a */
    private void m62341a(XmlWriter xmlWriter, MetricsFilter metricsFilter) {
        if (metricsFilter != null) {
            xmlWriter.m63234a("Filter");
            m62340a(xmlWriter, metricsFilter.getPredicate());
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private void m62340a(XmlWriter xmlWriter, MetricsFilterPredicate metricsFilterPredicate) {
        if (metricsFilterPredicate != null) {
            metricsFilterPredicate.accept(new MetricsPredicateVisitorImpl(xmlWriter));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.amazonaws.services.s3.model.transform.BucketConfigurationXmlFactory$MetricsPredicateVisitorImpl */
    /* loaded from: classes2.dex */
    public class MetricsPredicateVisitorImpl implements MetricsPredicateVisitor {

        /* renamed from: b */
        private final XmlWriter f8888b;

        public MetricsPredicateVisitorImpl(XmlWriter xmlWriter) {
            this.f8888b = xmlWriter;
        }

        @Override // com.amazonaws.services.p092s3.model.metrics.MetricsPredicateVisitor
        /* renamed from: a */
        public void mo62307a(MetricsPrefixPredicate metricsPrefixPredicate) {
            BucketConfigurationXmlFactory.this.m62339a(this.f8888b, metricsPrefixPredicate.getPrefix());
        }

        @Override // com.amazonaws.services.p092s3.model.metrics.MetricsPredicateVisitor
        /* renamed from: a */
        public void mo62306a(MetricsTagPredicate metricsTagPredicate) {
            BucketConfigurationXmlFactory.this.m62353a(this.f8888b, metricsTagPredicate.getTag());
        }

        @Override // com.amazonaws.services.p092s3.model.metrics.MetricsPredicateVisitor
        /* renamed from: a */
        public void mo62308a(MetricsAndOperator metricsAndOperator) {
            this.f8888b.m63234a("And");
            for (MetricsFilterPredicate metricsFilterPredicate : metricsAndOperator.getOperands()) {
                metricsFilterPredicate.accept(this);
            }
            this.f8888b.m63235a();
        }
    }

    /* renamed from: a */
    private void m62338a(XmlWriter xmlWriter, String str, String str2) {
        if (str2 != null) {
            xmlWriter.m63234a(str).m63228b(str2).m63235a();
        }
    }

    /* renamed from: b */
    private void m62317b(XmlWriter xmlWriter, BucketLifecycleConfiguration.Rule rule) {
        if (rule.getFilter() == null) {
            xmlWriter.m63234a("Prefix").m63228b(rule.getPrefix() == null ? "" : rule.getPrefix()).m63235a();
        } else if (rule.getPrefix() != null) {
            throw new IllegalArgumentException("Prefix cannot be used with Filter. Use LifecyclePrefixPredicate to create a LifecycleFilter");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m62339a(XmlWriter xmlWriter, String str) {
        m62338a(xmlWriter, "Prefix", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m62353a(XmlWriter xmlWriter, Tag tag) {
        if (tag != null) {
            xmlWriter.m63234a("Tag");
            xmlWriter.m63234a("Key").m63228b(tag.getKey()).m63235a();
            xmlWriter.m63234a("Value").m63228b(tag.getValue()).m63235a();
            xmlWriter.m63235a();
        }
    }

    /* renamed from: a */
    private <T> boolean m62318a(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }
}
