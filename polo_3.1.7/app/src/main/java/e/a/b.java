package e.a;

import com.amazonaws.RequestClientOptions;
import e.a.j.c;
import e.a.p.f;

/* compiled from: AmazonWebServiceRequest.java */
/* loaded from: classes.dex */
public abstract class b implements Cloneable {
    public b cloneSource;
    public c credentials;
    public e.a.k.b generalProgressListener;
    public final RequestClientOptions requestClientOptions = new RequestClientOptions();
    @Deprecated
    public f requestMetricCollector;

    private void setCloneSource(b bVar) {
        this.cloneSource = bVar;
    }

    public final <T extends b> T copyBaseTo(T t) {
        t.setGeneralProgressListener(this.generalProgressListener);
        t.setRequestMetricCollector(this.requestMetricCollector);
        return t;
    }

    public b getCloneRoot() {
        b bVar = this.cloneSource;
        if (bVar != null) {
            while (bVar.getCloneSource() != null) {
                bVar = bVar.getCloneSource();
            }
        }
        return bVar;
    }

    public b getCloneSource() {
        return this.cloneSource;
    }

    public e.a.k.b getGeneralProgressListener() {
        return this.generalProgressListener;
    }

    public RequestClientOptions getRequestClientOptions() {
        return this.requestClientOptions;
    }

    public c getRequestCredentials() {
        return this.credentials;
    }

    @Deprecated
    public f getRequestMetricCollector() {
        return this.requestMetricCollector;
    }

    public void setGeneralProgressListener(e.a.k.b bVar) {
        this.generalProgressListener = bVar;
    }

    public void setRequestCredentials(c cVar) {
        this.credentials = cVar;
    }

    @Deprecated
    public void setRequestMetricCollector(f fVar) {
        this.requestMetricCollector = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends b> T withGeneralProgressListener(e.a.k.b bVar) {
        setGeneralProgressListener(bVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public <T extends b> T withRequestMetricCollector(f fVar) {
        setRequestMetricCollector(fVar);
        return this;
    }

    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.setCloneSource(this);
            return bVar;
        } catch (CloneNotSupportedException e2) {
            throw new IllegalStateException("Got a CloneNotSupportedException from Object.clone() even though we're Cloneable!", e2);
        }
    }
}
