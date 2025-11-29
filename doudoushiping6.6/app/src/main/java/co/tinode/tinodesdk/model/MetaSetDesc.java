package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/* loaded from: classes3.dex */
public class MetaSetDesc<P, R> {
    public Defacs defacs;
    @JsonProperty(m54883a = "private")
    public R priv;
    @JsonProperty(m54883a = "public")
    public P pub;

    public MetaSetDesc() {
    }

    public MetaSetDesc(P p, R r, Defacs defacs) {
        this.defacs = defacs;
        this.pub = p;
        this.priv = r;
    }

    public MetaSetDesc(P p, R r) {
        this(p, r, null);
    }

    public MetaSetDesc(Defacs defacs) {
        this(null, null, defacs);
    }
}
