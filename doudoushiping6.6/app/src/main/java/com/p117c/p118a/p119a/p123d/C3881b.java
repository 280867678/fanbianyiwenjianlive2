package com.p117c.p118a.p119a.p123d;

import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.p232c.C7251a;
import com.googlecode.mp4parser.authoring.p232c.C7253b;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3853bf;
import com.p117c.p118a.p119a.p122c.C3863a;
import java.util.AbstractList;
import java.util.List;

/* renamed from: com.c.a.a.d.b */
/* loaded from: classes2.dex */
public class C3881b extends AbstractList<AbstractC7257f> {

    /* renamed from: a */
    List<AbstractC7257f> f11415a;

    public C3881b(C3853bf bfVar, C3927f... fVarArr) {
        AbstractC3905j e = ((AbstractC3879d) bfVar.mo44138e()).mo44138e();
        if (!bfVar.mo44138e().mo45090a(C3863a.class).isEmpty()) {
            this.f11415a = new C7253b(bfVar.m57654a().m57635j(), e, fVarArr);
        } else if (fVarArr.length <= 0) {
            this.f11415a = new C7251a(bfVar.m57654a().m57635j(), e);
        } else {
            throw new RuntimeException("The TrackBox comes from a standard MP4 file. Only use the additionalFragments param if you are dealing with ( fragmented MP4 files AND additional fragments in standalone files )");
        }
    }

    /* renamed from: a */
    public AbstractC7257f get(int i) {
        return this.f11415a.get(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11415a.size();
    }
}
