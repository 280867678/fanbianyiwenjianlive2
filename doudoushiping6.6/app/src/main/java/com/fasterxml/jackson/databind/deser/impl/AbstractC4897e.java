package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.e */
/* loaded from: classes4.dex */
public abstract class AbstractC4897e {

    /* renamed from: a */
    public final AbstractC4897e f14633a;

    /* renamed from: b */
    public final Object f14634b;

    /* renamed from: a */
    public abstract void mo53642a(Object obj) throws IOException, JsonProcessingException;

    protected AbstractC4897e(AbstractC4897e eVar, Object obj) {
        this.f14633a = eVar;
        this.f14634b = obj;
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.impl.e$c */
    /* loaded from: classes4.dex */
    static final class C4900c extends AbstractC4897e {

        /* renamed from: c */
        final SettableBeanProperty f14638c;

        public C4900c(AbstractC4897e eVar, Object obj, SettableBeanProperty settableBeanProperty) {
            super(eVar, obj);
            this.f14638c = settableBeanProperty;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.AbstractC4897e
        /* renamed from: a */
        public void mo53642a(Object obj) throws IOException, JsonProcessingException {
            this.f14638c.set(obj, this.f14634b);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.impl.e$a */
    /* loaded from: classes4.dex */
    static final class C4898a extends AbstractC4897e {

        /* renamed from: c */
        final SettableAnyProperty f14635c;

        /* renamed from: d */
        final String f14636d;

        public C4898a(AbstractC4897e eVar, Object obj, SettableAnyProperty settableAnyProperty, String str) {
            super(eVar, obj);
            this.f14635c = settableAnyProperty;
            this.f14636d = str;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.AbstractC4897e
        /* renamed from: a */
        public void mo53642a(Object obj) throws IOException, JsonProcessingException {
            this.f14635c.set(obj, this.f14636d, this.f14634b);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.impl.e$b */
    /* loaded from: classes4.dex */
    static final class C4899b extends AbstractC4897e {

        /* renamed from: c */
        final Object f14637c;

        public C4899b(AbstractC4897e eVar, Object obj, Object obj2) {
            super(eVar, obj);
            this.f14637c = obj2;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.AbstractC4897e
        /* renamed from: a */
        public void mo53642a(Object obj) throws IOException, JsonProcessingException {
            ((Map) obj).put(this.f14637c, this.f14634b);
        }
    }
}
