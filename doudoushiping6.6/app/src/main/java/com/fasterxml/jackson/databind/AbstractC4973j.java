package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4826l;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.cfg.MutableConfigOverride;
import com.fasterxml.jackson.databind.deser.AbstractC4876b;
import com.fasterxml.jackson.databind.deser.AbstractC4882f;
import com.fasterxml.jackson.databind.deser.AbstractC4884h;
import com.fasterxml.jackson.databind.deser.AbstractC4886i;
import com.fasterxml.jackson.databind.deser.AbstractC4911n;
import com.fasterxml.jackson.databind.introspect.AbstractC4950k;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.ser.AbstractC5051d;
import com.fasterxml.jackson.databind.ser.AbstractC5075l;
import com.fasterxml.jackson.databind.type.AbstractC5087b;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.Collection;

/* renamed from: com.fasterxml.jackson.databind.j */
/* loaded from: classes3.dex */
public abstract class AbstractC4973j implements AbstractC4826l {

    /* renamed from: com.fasterxml.jackson.databind.j$a */
    /* loaded from: classes3.dex */
    public interface AbstractC4974a {
        /* renamed from: a */
        Version mo53303a();

        /* renamed from: a */
        MutableConfigOverride mo53284a(Class<?> cls);

        /* renamed from: a */
        void mo53299a(AnnotationIntrospector annotationIntrospector);

        /* renamed from: a */
        void mo53296a(PropertyNamingStrategy propertyNamingStrategy);

        /* renamed from: a */
        void mo53294a(AbstractC4846a aVar);

        /* renamed from: a */
        void mo53293a(AbstractC4876b bVar);

        /* renamed from: a */
        void mo53292a(AbstractC4882f fVar);

        /* renamed from: a */
        void mo53291a(AbstractC4884h hVar);

        /* renamed from: a */
        void mo53290a(AbstractC4886i iVar);

        /* renamed from: a */
        void mo53289a(AbstractC4911n nVar);

        /* renamed from: a */
        void mo53288a(AbstractC4950k kVar);

        /* renamed from: a */
        void mo53287a(AbstractC5051d dVar);

        /* renamed from: a */
        void mo53286a(AbstractC5075l lVar);

        /* renamed from: a */
        void mo53285a(AbstractC5087b bVar);

        /* renamed from: a */
        void mo53283a(Class<?> cls, Class<?> cls2);

        /* renamed from: a */
        void mo53282a(Collection<Class<?>> collection);

        /* renamed from: a */
        void mo53281a(NamedType... namedTypeArr);

        /* renamed from: a */
        void mo53280a(Class<?>... clsArr);

        /* renamed from: a */
        boolean mo53302a(JsonFactory.Feature feature);

        /* renamed from: a */
        boolean mo53301a(JsonGenerator.Feature feature);

        /* renamed from: a */
        boolean mo53300a(JsonParser.Feature feature);

        /* renamed from: a */
        boolean mo53298a(DeserializationFeature deserializationFeature);

        /* renamed from: a */
        boolean mo53297a(MapperFeature mapperFeature);

        /* renamed from: a */
        boolean mo53295a(SerializationFeature serializationFeature);

        /* renamed from: b */
        <C extends AbstractC4811g> C mo53279b();

        /* renamed from: b */
        void mo53278b(AnnotationIntrospector annotationIntrospector);

        /* renamed from: b */
        void mo53277b(AbstractC5075l lVar);

        /* renamed from: c */
        TypeFactory mo53276c();
    }

    public abstract String getModuleName();

    public abstract void setupModule(AbstractC4974a aVar);

    @Override // com.fasterxml.jackson.core.AbstractC4826l
    public abstract Version version();

    public Object getTypeId() {
        return getClass().getName();
    }
}
