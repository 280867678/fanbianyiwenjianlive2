package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;

/* renamed from: com.fasterxml.jackson.databind.jsonFormatVisitors.b */
/* loaded from: classes3.dex */
public interface AbstractC4977b extends AbstractC4982e {
    /* renamed from: a */
    void mo53275a(JsonFormatTypes jsonFormatTypes) throws JsonMappingException;

    /* renamed from: a */
    void mo53274a(AbstractC4981d dVar, JavaType javaType) throws JsonMappingException;

    /* renamed from: com.fasterxml.jackson.databind.jsonFormatVisitors.b$a */
    /* loaded from: classes4.dex */
    public static class C4978a implements AbstractC4977b {

        /* renamed from: a */
        protected AbstractC5020l f14835a;

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4977b
        /* renamed from: a */
        public void mo53275a(JsonFormatTypes jsonFormatTypes) throws JsonMappingException {
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4977b
        /* renamed from: a */
        public void mo53274a(AbstractC4981d dVar, JavaType javaType) throws JsonMappingException {
        }

        public C4978a() {
        }

        public C4978a(AbstractC5020l lVar) {
            this.f14835a = lVar;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4982e
        /* renamed from: a */
        public AbstractC5020l mo53261a() {
            return this.f14835a;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4982e
        /* renamed from: a */
        public void mo53259a(AbstractC5020l lVar) {
            this.f14835a = lVar;
        }
    }
}
