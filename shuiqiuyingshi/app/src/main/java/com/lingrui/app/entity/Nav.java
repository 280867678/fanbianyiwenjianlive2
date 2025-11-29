package com.lingrui.app.entity;

import com.google.gson.annotations.SerializedName;
import org.seamless.xhtml.XHTML;

/* loaded from: classes6.dex */
public class Nav {
    private TypeExtendBean type_extend;
    private int type_id;
    private String type_name;

    public int getType_id() {
        return this.type_id;
    }

    public void setType_id(int i) {
        this.type_id = i;
    }

    public String getType_name() {
        return this.type_name;
    }

    public void setType_name(String str) {
        this.type_name = str;
    }

    public TypeExtendBean getType_extend() {
        return this.type_extend;
    }

    public void setType_extend(TypeExtendBean typeExtendBean) {
        this.type_extend = typeExtendBean;
    }

    /* loaded from: classes6.dex */
    public static class TypeExtendBean {
        private String area;
        @SerializedName(XHTML.ATTR.CLASS)
        private String classX;
        private String director;
        private String lang;
        private String star;
        private String state;
        private String version;
        private String year;

        public String getClassX() {
            return this.classX;
        }

        public void setClassX(String str) {
            this.classX = str;
        }

        public String getArea() {
            return this.area;
        }

        public void setArea(String str) {
            this.area = str;
        }

        public String getLang() {
            return this.lang;
        }

        public void setLang(String str) {
            this.lang = str;
        }

        public String getYear() {
            return this.year;
        }

        public void setYear(String str) {
            this.year = str;
        }

        public String getStar() {
            return this.star;
        }

        public void setStar(String str) {
            this.star = str;
        }

        public String getDirector() {
            return this.director;
        }

        public void setDirector(String str) {
            this.director = str;
        }

        public String getState() {
            return this.state;
        }

        public void setState(String str) {
            this.state = str;
        }

        public String getVersion() {
            return this.version;
        }

        public void setVersion(String str) {
            this.version = str;
        }

        public String toString() {
            return "TypeExtendBean{classX='" + this.classX + "', area='" + this.area + "', lang='" + this.lang + "', year='" + this.year + "', star='" + this.star + "', director='" + this.director + "', state='" + this.state + "', version='" + this.version + "'}";
        }
    }

    public String toString() {
        return "Nav{type_id=" + this.type_id + ", type_name='" + this.type_name + "', type_extend=" + this.type_extend + '}';
    }
}
