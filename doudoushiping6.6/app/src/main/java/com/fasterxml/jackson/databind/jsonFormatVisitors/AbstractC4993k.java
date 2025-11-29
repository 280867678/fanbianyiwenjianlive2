package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;

/* renamed from: com.fasterxml.jackson.databind.jsonFormatVisitors.k */
/* loaded from: classes4.dex */
public interface AbstractC4993k extends AbstractC4982e {
    /* renamed from: a */
    void mo53260a(BeanProperty beanProperty) throws JsonMappingException;

    /* renamed from: a */
    void mo53258a(String str, AbstractC4981d dVar, JavaType javaType) throws JsonMappingException;

    /* renamed from: b */
    void mo53257b(BeanProperty beanProperty) throws JsonMappingException;

    /* renamed from: b */
    void mo53256b(String str, AbstractC4981d dVar, JavaType javaType) throws JsonMappingException;

    /* renamed from: com.fasterxml.jackson.databind.jsonFormatVisitors.k$a */
    /* loaded from: classes4.dex */
    public static class C4994a implements AbstractC4993k {

        /* renamed from: a */
        protected AbstractC5020l f14838a;

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k
        /* renamed from: a */
        public void mo53260a(BeanProperty beanProperty) throws JsonMappingException {
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k
        /* renamed from: a */
        public void mo53258a(String str, AbstractC4981d dVar, JavaType javaType) throws JsonMappingException {
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k
        /* renamed from: b */
        public void mo53257b(BeanProperty beanProperty) throws JsonMappingException {
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k
        /* renamed from: b */
        public void mo53256b(String str, AbstractC4981d dVar, JavaType javaType) throws JsonMappingException {
        }

        public C4994a() {
        }

        public C4994a(AbstractC5020l lVar) {
            this.f14838a = lVar;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4982e
        /* renamed from: a */
        public AbstractC5020l mo53261a() {
            return this.f14838a;
        }

        @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4982e
        /* renamed from: a */
        public void mo53259a(AbstractC5020l lVar) {
            this.f14838a = lVar;
        }
    }
}
