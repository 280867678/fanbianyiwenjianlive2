package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;

/* renamed from: com.fasterxml.jackson.databind.jsonFormatVisitors.h */
/* loaded from: classes4.dex */
public interface AbstractC4987h extends AbstractC4982e {
    /* renamed from: a */
    void mo53264a(AbstractC4981d dVar, JavaType javaType) throws JsonMappingException;

    /* renamed from: b */
    void mo53263b(AbstractC4981d dVar, JavaType javaType) throws JsonMappingException;

    /* renamed from: com.fasterxml.jackson.databind.jsonFormatVisitors.h$a */
    /* loaded from: classes4.dex */
    public static class C4988a implements AbstractC4987h {

        /* renamed from: a */
        protected AbstractC5020l f14837a;

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4987h
        /* renamed from: a */
        public void mo53264a(AbstractC4981d dVar, JavaType javaType) throws JsonMappingException {
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4987h
        /* renamed from: b */
        public void mo53263b(AbstractC4981d dVar, JavaType javaType) throws JsonMappingException {
        }

        public C4988a() {
        }

        public C4988a(AbstractC5020l lVar) {
            this.f14837a = lVar;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4982e
        /* renamed from: a */
        public AbstractC5020l mo53261a() {
            return this.f14837a;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4982e
        /* renamed from: a */
        public void mo53259a(AbstractC5020l lVar) {
            this.f14837a = lVar;
        }
    }
}
