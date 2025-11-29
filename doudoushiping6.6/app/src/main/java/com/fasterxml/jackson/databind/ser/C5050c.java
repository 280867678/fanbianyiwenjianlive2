package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.ser.impl.C5061a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.fasterxml.jackson.databind.ser.c */
/* loaded from: classes3.dex */
public class C5050c {

    /* renamed from: i */
    private static final BeanPropertyWriter[] f14928i = new BeanPropertyWriter[0];

    /* renamed from: a */
    protected final AbstractC4862b f14929a;

    /* renamed from: b */
    protected SerializationConfig f14930b;

    /* renamed from: c */
    protected List<BeanPropertyWriter> f14931c;

    /* renamed from: d */
    protected BeanPropertyWriter[] f14932d;

    /* renamed from: e */
    protected C5048a f14933e;

    /* renamed from: f */
    protected Object f14934f;

    /* renamed from: g */
    protected AnnotatedMember f14935g;

    /* renamed from: h */
    protected C5061a f14936h;

    public C5050c(AbstractC4862b bVar) {
        this.f14931c = Collections.emptyList();
        this.f14929a = bVar;
    }

    protected C5050c(C5050c cVar) {
        this.f14931c = Collections.emptyList();
        this.f14929a = cVar.f14929a;
        this.f14931c = cVar.f14931c;
        this.f14932d = cVar.f14932d;
        this.f14933e = cVar.f14933e;
        this.f14934f = cVar.f14934f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m52995a(SerializationConfig serializationConfig) {
        this.f14930b = serializationConfig;
    }

    /* renamed from: a */
    public void m52990a(List<BeanPropertyWriter> list) {
        this.f14931c = list;
    }

    /* renamed from: a */
    public void m52989a(BeanPropertyWriter[] beanPropertyWriterArr) {
        if (beanPropertyWriterArr == null || beanPropertyWriterArr.length == this.f14931c.size()) {
            this.f14932d = beanPropertyWriterArr;
            return;
        }
        throw new IllegalArgumentException(String.format("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", Integer.valueOf(beanPropertyWriterArr.length), Integer.valueOf(this.f14931c.size())));
    }

    /* renamed from: a */
    public void m52993a(C5048a aVar) {
        this.f14933e = aVar;
    }

    /* renamed from: a */
    public void m52991a(Object obj) {
        this.f14934f = obj;
    }

    /* renamed from: a */
    public void m52994a(AnnotatedMember annotatedMember) {
        if (this.f14935g == null) {
            this.f14935g = annotatedMember;
            return;
        }
        throw new IllegalArgumentException("Multiple type ids specified with " + this.f14935g + " and " + annotatedMember);
    }

    /* renamed from: a */
    public void m52992a(C5061a aVar) {
        this.f14936h = aVar;
    }

    /* renamed from: a */
    public C4938b m52996a() {
        return this.f14929a.mo53449d();
    }

    /* renamed from: b */
    public AbstractC4862b m52988b() {
        return this.f14929a;
    }

    /* renamed from: c */
    public List<BeanPropertyWriter> m52987c() {
        return this.f14931c;
    }

    /* renamed from: d */
    public boolean m52986d() {
        List<BeanPropertyWriter> list = this.f14931c;
        return list != null && list.size() > 0;
    }

    /* renamed from: e */
    public BeanPropertyWriter[] m52985e() {
        return this.f14932d;
    }

    /* renamed from: f */
    public C5048a m52984f() {
        return this.f14933e;
    }

    /* renamed from: g */
    public Object m52983g() {
        return this.f14934f;
    }

    /* renamed from: h */
    public AnnotatedMember m52982h() {
        return this.f14935g;
    }

    /* renamed from: i */
    public C5061a m52981i() {
        return this.f14936h;
    }

    /* renamed from: j */
    public AbstractC4926g<?> m52980j() {
        BeanPropertyWriter[] beanPropertyWriterArr;
        List<BeanPropertyWriter> list = this.f14931c;
        if (list != null && !list.isEmpty()) {
            List<BeanPropertyWriter> list2 = this.f14931c;
            beanPropertyWriterArr = (BeanPropertyWriter[]) list2.toArray(new BeanPropertyWriter[list2.size()]);
            if (this.f14930b.isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (BeanPropertyWriter beanPropertyWriter : beanPropertyWriterArr) {
                    beanPropertyWriter.fixAccess(this.f14930b);
                }
            }
        } else if (this.f14933e == null && this.f14936h == null) {
            return null;
        } else {
            beanPropertyWriterArr = f14928i;
        }
        BeanPropertyWriter[] beanPropertyWriterArr2 = this.f14932d;
        if (beanPropertyWriterArr2 == null || beanPropertyWriterArr2.length == this.f14931c.size()) {
            C5048a aVar = this.f14933e;
            if (aVar != null) {
                aVar.m53000a(this.f14930b);
            }
            if (this.f14935g != null && this.f14930b.isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                this.f14935g.fixAccess(this.f14930b.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new BeanSerializer(this.f14929a.m53818a(), this, beanPropertyWriterArr, this.f14932d);
        }
        throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(this.f14931c.size()), Integer.valueOf(this.f14932d.length)));
    }

    /* renamed from: k */
    public BeanSerializer m52979k() {
        return BeanSerializer.createDummy(this.f14929a.m53818a());
    }
}
