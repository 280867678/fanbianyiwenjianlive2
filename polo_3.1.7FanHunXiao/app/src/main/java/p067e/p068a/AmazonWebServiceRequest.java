package p067e.p068a;

import com.amazonaws.RequestClientOptions;
import p067e.p068a.p069j.AWSCredentials;
import p067e.p068a.p070k.ProgressListener;
import p067e.p068a.p076p.RequestMetricCollector;

/* renamed from: e.a.b */
/* loaded from: classes.dex */
public abstract class AmazonWebServiceRequest implements Cloneable {
    public AmazonWebServiceRequest cloneSource;
    public AWSCredentials credentials;
    public ProgressListener generalProgressListener;
    public final RequestClientOptions requestClientOptions = new RequestClientOptions();
    @Deprecated
    public RequestMetricCollector requestMetricCollector;

    private void setCloneSource(AmazonWebServiceRequest bVar) {
        this.cloneSource = bVar;
    }

    public final <T extends AmazonWebServiceRequest> T copyBaseTo(T t) {
        t.setGeneralProgressListener(this.generalProgressListener);
        t.setRequestMetricCollector(this.requestMetricCollector);
        return t;
    }

    public AmazonWebServiceRequest getCloneRoot() {
        AmazonWebServiceRequest bVar = this.cloneSource;
        if (bVar != null) {
            while (bVar.getCloneSource() != null) {
                bVar = bVar.getCloneSource();
            }
        }
        return bVar;
    }

    public AmazonWebServiceRequest getCloneSource() {
        return this.cloneSource;
    }

    public ProgressListener getGeneralProgressListener() {
        return this.generalProgressListener;
    }

    public RequestClientOptions getRequestClientOptions() {
        return this.requestClientOptions;
    }

    public AWSCredentials getRequestCredentials() {
        return this.credentials;
    }

    @Deprecated
    public RequestMetricCollector getRequestMetricCollector() {
        return this.requestMetricCollector;
    }

    public void setGeneralProgressListener(ProgressListener bVar) {
        this.generalProgressListener = bVar;
    }

    public void setRequestCredentials(AWSCredentials cVar) {
        this.credentials = cVar;
    }

    @Deprecated
    public void setRequestMetricCollector(RequestMetricCollector fVar) {
        this.requestMetricCollector = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends AmazonWebServiceRequest> T withGeneralProgressListener(ProgressListener bVar) {
        setGeneralProgressListener(bVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public <T extends AmazonWebServiceRequest> T withRequestMetricCollector(RequestMetricCollector fVar) {
        setRequestMetricCollector(fVar);
        return this;
    }

    public AmazonWebServiceRequest clone() {
        try {
            AmazonWebServiceRequest bVar = (AmazonWebServiceRequest) super.clone();
            bVar.setCloneSource(this);
            return bVar;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("Got a CloneNotSupportedException from Object.clone() even though we're Cloneable!", e);
        }
    }
}
