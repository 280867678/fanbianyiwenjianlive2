package org.fourthline.cling.support.model;

import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.w3c.dom.Element;

public abstract class DIDLObject {
    protected Class clazz;
    protected String creator;
    protected List<DescMeta> descMetadata;
    protected String id;
    protected String parentID;
    protected List<Property> properties;
    protected List<Res> resources;
    protected boolean restricted;
    protected String title;
    protected WriteStatus writeStatus;

    public static class Class {
        protected String friendlyName;
        protected boolean includeDerived;
        protected String value;

        public Class(String str) {
            this.value = str;
        }

        public Class(String str, String str2) {
            this.value = str;
            this.friendlyName = str2;
        }

        public Class(String str, String str2, boolean z) {
            this.value = str;
            this.friendlyName = str2;
            this.includeDerived = z;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String str) {
            this.value = str;
        }

        public String getFriendlyName() {
            return this.friendlyName;
        }

        public void setFriendlyName(String str) {
            this.friendlyName = str;
        }

        public boolean isIncludeDerived() {
            return this.includeDerived;
        }

        public void setIncludeDerived(boolean z) {
            this.includeDerived = z;
        }

        public boolean equals(DIDLObject dIDLObject) {
            return getValue().equals(dIDLObject.getClazz().getValue());
        }
    }

    public static abstract class Property<V> {
        private final List<Property<DIDLAttribute>> attributes;
        private final String descriptorName;
        private V value;

        public interface NAMESPACE {
        }

        public static class DC {

            public interface NAMESPACE extends NAMESPACE {
                public static final String URI = "http://purl.org/dc/elements/1.1/";
            }

            public static class CONTRIBUTOR extends Property<Person> implements NAMESPACE {
                public CONTRIBUTOR(org.fourthline.cling.support.model.Person r2) {
                    /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: SSA rename variables already executed
	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:120)
	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:52)
	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:42)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                    /*
                    r1 = this;
                    r0 = 0;
                    r1.<init>(r2, r0);
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.DIDLObject.Property.DC.CONTRIBUTOR.<init>(org.fourthline.cling.support.model.Person):void");
                }
            }

            public static class DATE extends Property<String> implements NAMESPACE {
                public DATE(java.lang.String r2) {
                    /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: SSA rename variables already executed
	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:120)
	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:52)
	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:42)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                    /*
                    r1 = this;
                    r0 = 0;
                    r1.<init>(r2, r0);
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.DIDLObject.Property.DC.DATE.<init>(java.lang.String):void");
                }
            }

            public static class DESCRIPTION extends Property<String> implements NAMESPACE {
                public DESCRIPTION(String str) {
                    super(r2, null);
                }
            }

            public static class LANGUAGE extends Property<String> implements NAMESPACE {
                public LANGUAGE(String str) {
                    super(r2, null);
                }
            }

            public static class PUBLISHER extends Property<Person> implements NAMESPACE {
                public PUBLISHER(Person person) {
                    super(r2, null);
                }
            }

            public static class RELATION extends Property<URI> implements NAMESPACE {
                public RELATION(URI uri) {
                    super(r2, null);
                }
            }

            public static class RIGHTS extends Property<String> implements NAMESPACE {
                public RIGHTS(String str) {
                    super(r2, null);
                }
            }
        }

        public static abstract class DLNA {

            public interface NAMESPACE extends NAMESPACE {
                public static final String URI = "urn:schemas-dlna-org:metadata-1-0/";
            }

            public static class PROFILE_ID extends Property<DIDLAttribute> implements NAMESPACE {
                public PROFILE_ID() {
                    this(null);
                }

                public PROFILE_ID(DIDLAttribute dIDLAttribute) {
                    super(r2, "profileID");
                }
            }
        }

        public static class PropertyPersonWithRole extends Property<PersonWithRole> {
            public PropertyPersonWithRole(String str) {
                super(r1);
            }

            public PropertyPersonWithRole(PersonWithRole personWithRole, String str) {
                super(r1, r2);
            }

            public void setOnElement(Element element) {
                if (getValue() != null) {
                    ((PersonWithRole) getValue()).setOnElement(r2);
                }
            }
        }

        public static abstract class SEC {

            public interface NAMESPACE extends NAMESPACE {
                public static final String URI = "http://www.sec.co.kr/";
            }

            public static class CAPTIONINFO extends Property<URI> implements NAMESPACE {
                public CAPTIONINFO() {
                    this(null);
                }

                public CAPTIONINFO(URI uri) {
                    super(r2, "CaptionInfo");
                }

                public CAPTIONINFO(URI uri, List<Property<DIDLAttribute>> list) {
                    super(r2, "CaptionInfo", r3);
                }
            }

            public static class CAPTIONINFOEX extends Property<URI> implements NAMESPACE {
                public CAPTIONINFOEX() {
                    this(null);
                }

                public CAPTIONINFOEX(URI uri) {
                    super(r2, "CaptionInfoEx");
                }

                public CAPTIONINFOEX(URI uri, List<Property<DIDLAttribute>> list) {
                    super(r2, "CaptionInfoEx", r3);
                }
            }

            public static class TYPE extends Property<DIDLAttribute> implements NAMESPACE {
                public TYPE() {
                    this(null);
                }

                public TYPE(DIDLAttribute dIDLAttribute) {
                    super(r2, "type");
                }
            }
        }

        public static abstract class UPNP {

            public interface NAMESPACE extends NAMESPACE {
                public static final String URI = "urn:schemas-upnp-org:metadata-1-0/upnp/";
            }

            public static class ACTOR extends PropertyPersonWithRole implements NAMESPACE {
                public ACTOR(PersonWithRole personWithRole) {
                    super(r2, null);
                }
            }

            public static class ALBUM extends Property<String> implements NAMESPACE {
                public ALBUM(String str) {
                    super(r2, null);
                }
            }

            public static class ALBUM_ART_URI extends Property<URI> implements NAMESPACE {
                public ALBUM_ART_URI() {
                    this(null);
                }

                public ALBUM_ART_URI(URI uri) {
                    super(r2, "albumArtURI");
                }

                public ALBUM_ART_URI(URI uri, List<Property<DIDLAttribute>> list) {
                    super(r2, "albumArtURI", r3);
                }
            }

            public static class ARTIST extends PropertyPersonWithRole implements NAMESPACE {
                public ARTIST(PersonWithRole personWithRole) {
                    super(r2, null);
                }
            }

            public static class ARTIST_DISCO_URI extends Property<URI> implements NAMESPACE {
                public ARTIST_DISCO_URI() {
                    this(null);
                }

                public ARTIST_DISCO_URI(URI uri) {
                    super(r2, "artistDiscographyURI");
                }
            }

            public static class AUTHOR extends PropertyPersonWithRole implements NAMESPACE {
                public AUTHOR(PersonWithRole personWithRole) {
                    super(r2, null);
                }
            }

            public static class CHANNEL_NAME extends Property<String> implements NAMESPACE {
                public CHANNEL_NAME() {
                    this(null);
                }

                public CHANNEL_NAME(String str) {
                    super(r2, "channelName");
                }
            }

            public static class CHANNEL_NR extends Property<Integer> implements NAMESPACE {
                public CHANNEL_NR() {
                    this(null);
                }

                public CHANNEL_NR(Integer num) {
                    super(r2, "channelNr");
                }
            }

            public static class DIRECTOR extends Property<Person> implements NAMESPACE {
                public DIRECTOR(Person person) {
                    super(r2, null);
                }
            }

            public static class DVD_REGION_CODE extends Property<Integer> implements NAMESPACE {
                public DVD_REGION_CODE() {
                    this(null);
                }

                public DVD_REGION_CODE(Integer num) {
                    super(r2, "DVDRegionCode");
                }
            }

            public static class GENRE extends Property<String> implements NAMESPACE {
                public GENRE(String str) {
                    super(r2, null);
                }
            }

            public static class ICON extends Property<URI> implements NAMESPACE {
                public ICON() {
                    this(null);
                }

                public ICON(URI uri) {
                    super(r2, Application.icon);
                }
            }

            public static class LONG_DESCRIPTION extends Property<String> implements NAMESPACE {
                public LONG_DESCRIPTION() {
                    this(null);
                }

                public LONG_DESCRIPTION(String str) {
                    super(r2, "longDescription");
                }
            }

            public static class LYRICS_URI extends Property<URI> implements NAMESPACE {
                public LYRICS_URI() {
                    this(null);
                }

                public LYRICS_URI(URI uri) {
                    super(r2, "lyricsURI");
                }
            }

            public static class ORIGINAL_TRACK_NUMBER extends Property<Integer> implements NAMESPACE {
                public ORIGINAL_TRACK_NUMBER() {
                    this(null);
                }

                public ORIGINAL_TRACK_NUMBER(Integer num) {
                    super(r2, "originalTrackNumber");
                }
            }

            public static class PLAYLIST extends Property<String> implements NAMESPACE {
                public PLAYLIST(String str) {
                    super(r2, null);
                }
            }

            public static class PRODUCER extends Property<Person> implements NAMESPACE {
                public PRODUCER(Person person) {
                    super(r2, null);
                }
            }

            public static class RADIO_BAND extends Property<String> implements NAMESPACE {
                public RADIO_BAND() {
                    this(null);
                }

                public RADIO_BAND(String str) {
                    super(r2, "radioBand");
                }
            }

            public static class RADIO_CALL_SIGN extends Property<String> implements NAMESPACE {
                public RADIO_CALL_SIGN() {
                    this(null);
                }

                public RADIO_CALL_SIGN(String str) {
                    super(r2, "radioCallSign");
                }
            }

            public static class RADIO_STATION_ID extends Property<String> implements NAMESPACE {
                public RADIO_STATION_ID() {
                    this(null);
                }

                public RADIO_STATION_ID(String str) {
                    super(r2, "radioStationID");
                }
            }

            public static class RATING extends Property<String> implements NAMESPACE {
                public RATING(String str) {
                    super(r2, null);
                }
            }

            public static class REGION extends Property<String> implements NAMESPACE {
                public REGION(String str) {
                    super(r2, null);
                }
            }

            public static class SCHEDULED_END_TIME extends Property<String> implements NAMESPACE {
                public SCHEDULED_END_TIME() {
                    this(null);
                }

                public SCHEDULED_END_TIME(String str) {
                    super(r2, "scheduledEndTime");
                }
            }

            public static class SCHEDULED_START_TIME extends Property<String> implements NAMESPACE {
                public SCHEDULED_START_TIME() {
                    this(null);
                }

                public SCHEDULED_START_TIME(String str) {
                    super(r2, "scheduledStartTime");
                }
            }

            public static class STORAGE_FREE extends Property<Long> implements NAMESPACE {
                public STORAGE_FREE() {
                    this(null);
                }

                public STORAGE_FREE(Long l) {
                    super(r2, "storageFree");
                }
            }

            public static class STORAGE_MAX_PARTITION extends Property<Long> implements NAMESPACE {
                public STORAGE_MAX_PARTITION() {
                    this(null);
                }

                public STORAGE_MAX_PARTITION(Long l) {
                    super(r2, "storageMaxPartition");
                }
            }

            public static class STORAGE_MEDIUM extends Property<StorageMedium> implements NAMESPACE {
                public STORAGE_MEDIUM() {
                    this(null);
                }

                public STORAGE_MEDIUM(StorageMedium storageMedium) {
                    super(r2, "storageMedium");
                }
            }

            public static class STORAGE_TOTAL extends Property<Long> implements NAMESPACE {
                public STORAGE_TOTAL() {
                    this(null);
                }

                public STORAGE_TOTAL(Long l) {
                    super(r2, "storageTotal");
                }
            }

            public static class STORAGE_USED extends Property<Long> implements NAMESPACE {
                public STORAGE_USED() {
                    this(null);
                }

                public STORAGE_USED(Long l) {
                    super(r2, "storageUsed");
                }
            }

            public static class TOC extends Property<String> implements NAMESPACE {
                public TOC(String str) {
                    super(r2, null);
                }
            }

            public static class USER_ANNOTATION extends Property<String> implements NAMESPACE {
                public USER_ANNOTATION() {
                    this(null);
                }

                public USER_ANNOTATION(String str) {
                    super(r2, "userAnnotation");
                }
            }
        }

        protected Property() {
            this(null, null);
        }

        protected Property(String str) {
            this(null, r2);
        }

        protected Property(V v, String str) {
            this.attributes = new ArrayList();
            this.value = r2;
            if (r3 == null) {
                r3 = getClass().getSimpleName().toLowerCase(Locale.ROOT).replace("didlobject$property$upnp$", "");
            }
            this.descriptorName = r3;
        }

        protected Property(V v, String str, List<Property<DIDLAttribute>> list) {
            this.attributes = new ArrayList();
            this.value = r2;
            if (r3 == null) {
                r3 = getClass().getSimpleName().toLowerCase(Locale.ROOT).replace("didlobject$property$upnp$", "");
            }
            this.descriptorName = r3;
            this.attributes.addAll(r4);
        }

        public V getValue() {
            return this.value;
        }

        public void setValue(V v) {
            this.value = r1;
        }

        public String getDescriptorName() {
            return this.descriptorName;
        }

        public void setOnElement(Element element) {
            r6.setTextContent(toString());
            for (Property property : this.attributes) {
                String namespaceURI = ((DIDLAttribute) property.getValue()).getNamespaceURI();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(((DIDLAttribute) property.getValue()).getPrefix());
                stringBuilder.append(':');
                stringBuilder.append(property.getDescriptorName());
                r6.setAttributeNS(namespaceURI, stringBuilder.toString(), ((DIDLAttribute) property.getValue()).getValue());
            }
        }

        public void addAttribute(Property<DIDLAttribute> property) {
            this.attributes.add(r2);
        }

        public void removeAttribute(Property<DIDLAttribute> property) {
            this.attributes.remove(r2);
        }

        public void removeAttribute(String str) {
            for (Property property : this.attributes) {
                if (property.getDescriptorName().equals(r4)) {
                    removeAttribute(property);
                    return;
                }
            }
        }

        public Property<DIDLAttribute> getAttribute(String str) {
            for (Property<DIDLAttribute> property : this.attributes) {
                if (property.getDescriptorName().equals(r4)) {
                    return property;
                }
            }
            return null;
        }

        public String toString() {
            return getValue() != null ? getValue().toString() : "";
        }
    }

    protected DIDLObject() {
        this.restricted = true;
        this.resources = new ArrayList();
        this.properties = new ArrayList();
        this.descMetadata = new ArrayList();
    }

    protected DIDLObject(DIDLObject dIDLObject) {
        this(dIDLObject.getId(), dIDLObject.getParentID(), dIDLObject.getTitle(), dIDLObject.getCreator(), dIDLObject.isRestricted(), dIDLObject.getWriteStatus(), dIDLObject.getClazz(), dIDLObject.getResources(), dIDLObject.getProperties(), dIDLObject.getDescMetadata());
    }

    protected DIDLObject(String str, String str2, String str3, String str4, boolean z, WriteStatus writeStatus, Class classR, List<Res> list, List<Property> list2, List<DescMeta> list3) {
        this.restricted = true;
        this.resources = new ArrayList();
        this.properties = new ArrayList();
        this.descMetadata = new ArrayList();
        this.id = str;
        this.parentID = str2;
        this.title = str3;
        this.creator = str4;
        this.restricted = z;
        this.writeStatus = writeStatus;
        this.clazz = classR;
        this.resources = list;
        this.properties = list2;
        this.descMetadata = list3;
    }

    public String getId() {
        return this.id;
    }

    public DIDLObject setId(String str) {
        this.id = str;
        return this;
    }

    public String getParentID() {
        return this.parentID;
    }

    public DIDLObject setParentID(String str) {
        this.parentID = str;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public DIDLObject setTitle(String str) {
        this.title = str;
        return this;
    }

    public String getCreator() {
        return this.creator;
    }

    public DIDLObject setCreator(String str) {
        this.creator = str;
        return this;
    }

    public boolean isRestricted() {
        return this.restricted;
    }

    public DIDLObject setRestricted(boolean z) {
        this.restricted = z;
        return this;
    }

    public WriteStatus getWriteStatus() {
        return this.writeStatus;
    }

    public DIDLObject setWriteStatus(WriteStatus writeStatus) {
        this.writeStatus = writeStatus;
        return this;
    }

    public Res getFirstResource() {
        return getResources().size() > 0 ? (Res) getResources().get(0) : null;
    }

    public List<Res> getResources() {
        return this.resources;
    }

    public DIDLObject setResources(List<Res> list) {
        this.resources = list;
        return this;
    }

    public DIDLObject addResource(Res res) {
        getResources().add(res);
        return this;
    }

    public Class getClazz() {
        return this.clazz;
    }

    public DIDLObject setClazz(Class classR) {
        this.clazz = classR;
        return this;
    }

    public List<Property> getProperties() {
        return this.properties;
    }

    public DIDLObject setProperties(List<Property> list) {
        this.properties = list;
        return this;
    }

    public DIDLObject addProperty(Property property) {
        if (property == null) {
            return this;
        }
        getProperties().add(property);
        return this;
    }

    public DIDLObject replaceFirstProperty(Property property) {
        if (property == null) {
            return this;
        }
        Iterator it = getProperties().iterator();
        while (it.hasNext()) {
            if (((Property) it.next()).getClass().isAssignableFrom(property.getClass())) {
                it.remove();
            }
        }
        addProperty(property);
        return this;
    }

    public DIDLObject replaceProperties(Class<? extends Property> cls, Property[] propertyArr) {
        if (propertyArr.length == 0) {
            return this;
        }
        removeProperties(cls);
        return addProperties(propertyArr);
    }

    public DIDLObject addProperties(Property[] propertyArr) {
        if (propertyArr == null) {
            return this;
        }
        for (Property addProperty : propertyArr) {
            addProperty(addProperty);
        }
        return this;
    }

    public DIDLObject removeProperties(Class<? extends Property> cls) {
        Iterator it = getProperties().iterator();
        while (it.hasNext()) {
            if (cls.isInstance((Property) it.next())) {
                it.remove();
            }
        }
        return this;
    }

    public boolean hasProperty(Class<? extends Property> cls) {
        for (Property isInstance : getProperties()) {
            if (cls.isInstance(isInstance)) {
                return true;
            }
        }
        return null;
    }

    public <V> Property<V> getFirstProperty(Class<? extends Property<V>> cls) {
        for (Property<V> property : getProperties()) {
            if (cls.isInstance(property)) {
                return property;
            }
        }
        return null;
    }

    public <V> Property<V> getLastProperty(Class<? extends Property<V>> cls) {
        Property<V> property = null;
        for (Property<V> property2 : getProperties()) {
            if (cls.isInstance(property2)) {
                property = property2;
            }
        }
        return property;
    }

    public <V> Property<V>[] getProperties(Class<? extends Property<V>> cls) {
        List arrayList = new ArrayList();
        for (Property property : getProperties()) {
            if (cls.isInstance(property)) {
                arrayList.add(property);
            }
        }
        return (Property[]) arrayList.toArray(new Property[arrayList.size()]);
    }

    public <V> Property<V>[] getPropertiesByNamespace(Class<? extends NAMESPACE> cls) {
        List arrayList = new ArrayList();
        for (Property property : getProperties()) {
            if (cls.isInstance(property)) {
                arrayList.add(property);
            }
        }
        return (Property[]) arrayList.toArray(new Property[arrayList.size()]);
    }

    public <V> V getFirstPropertyValue(Class<? extends Property<V>> cls) {
        cls = getFirstProperty(cls);
        if (cls == null) {
            return null;
        }
        return cls.getValue();
    }

    public <V> List<V> getPropertyValues(Class<? extends Property<V>> cls) {
        List<V> arrayList = new ArrayList();
        for (Property value : getProperties(cls)) {
            arrayList.add(value.getValue());
        }
        return arrayList;
    }

    public List<DescMeta> getDescMetadata() {
        return this.descMetadata;
    }

    public void setDescMetadata(List<DescMeta> list) {
        this.descMetadata = list;
    }

    public DIDLObject addDescMetadata(DescMeta descMeta) {
        getDescMetadata().add(descMeta);
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                return this.id.equals(((DIDLObject) obj).id) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.id.hashCode();
    }
}
