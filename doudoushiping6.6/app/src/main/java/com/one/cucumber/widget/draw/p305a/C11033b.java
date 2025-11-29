package com.one.cucumber.widget.draw.p305a;

import android.graphics.Paint;
import android.graphics.Path;
import android.support.annotation.AbstractC0209ag;

/* renamed from: com.one.cucumber.widget.draw.a.b */
/* loaded from: classes4.dex */
public class C11033b implements AbstractC11032a {

    /* renamed from: a */
    protected final Path f37782a = new Path();

    /* renamed from: b */
    private final Paint f37783b = new Paint(1);

    /* renamed from: c */
    private AbstractC11034a f37784c = null;

    /* renamed from: com.one.cucumber.widget.draw.a.b$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11034a {
        /* renamed from: a */
        Path mo34902a(int i, int i2);

        /* renamed from: a */
        boolean mo34903a();
    }

    public C11033b() {
        this.f37783b.setColor(-16777216);
        this.f37783b.setStyle(Paint.Style.FILL);
        this.f37783b.setAntiAlias(true);
        this.f37783b.setStrokeWidth(1.0f);
    }

    @Override // com.one.cucumber.widget.draw.p305a.AbstractC11032a
    /* renamed from: b */
    public Paint mo34910b() {
        return this.f37783b;
    }

    @Override // com.one.cucumber.widget.draw.p305a.AbstractC11032a
    /* renamed from: c */
    public boolean mo34908c() {
        AbstractC11034a aVar = this.f37784c;
        return aVar != null && aVar.mo34903a();
    }

    @AbstractC0209ag
    /* renamed from: c */
    protected final Path m34907c(int i, int i2) {
        AbstractC11034a aVar = this.f37784c;
        if (aVar != null) {
            return aVar.mo34902a(i, i2);
        }
        return null;
    }

    /* renamed from: a */
    public void m34911a(AbstractC11034a aVar) {
        this.f37784c = aVar;
    }

    @Override // com.one.cucumber.widget.draw.p305a.AbstractC11032a
    /* renamed from: a */
    public Path mo34912a(int i, int i2) {
        return this.f37782a;
    }

    @Override // com.one.cucumber.widget.draw.p305a.AbstractC11032a
    @AbstractC0209ag
    /* renamed from: a */
    public Path mo34913a() {
        return this.f37782a;
    }

    @Override // com.one.cucumber.widget.draw.p305a.AbstractC11032a
    /* renamed from: b */
    public void mo34909b(int i, int i2) {
        this.f37782a.reset();
        Path c = m34907c(i, i2);
        if (c != null) {
            this.f37782a.set(c);
        }
    }
}
