package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;

/* renamed from: com.fasterxml.jackson.databind.cfg.b */
/* loaded from: classes3.dex */
public abstract class AbstractC4865b {
    protected JsonFormat.Value _format;
    protected JsonIgnoreProperties.Value _ignorals;
    protected JsonInclude.Value _include;
    protected JsonInclude.Value _includeAsProperty;
    protected Boolean _isIgnoredType;
    protected Boolean _mergeable;
    protected JsonSetter.Value _setterInfo;
    protected JsonAutoDetect.Value _visibility;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4865b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4865b(AbstractC4865b bVar) {
        this._format = bVar._format;
        this._include = bVar._include;
        this._includeAsProperty = bVar._includeAsProperty;
        this._ignorals = bVar._ignorals;
        this._setterInfo = bVar._setterInfo;
        this._visibility = bVar._visibility;
        this._isIgnoredType = bVar._isIgnoredType;
        this._mergeable = bVar._mergeable;
    }

    public static AbstractC4865b empty() {
        return C4866a.f14527a;
    }

    public JsonFormat.Value getFormat() {
        return this._format;
    }

    public JsonInclude.Value getInclude() {
        return this._include;
    }

    public JsonInclude.Value getIncludeAsProperty() {
        return this._includeAsProperty;
    }

    public JsonIgnoreProperties.Value getIgnorals() {
        return this._ignorals;
    }

    public Boolean getIsIgnoredType() {
        return this._isIgnoredType;
    }

    public JsonSetter.Value getSetterInfo() {
        return this._setterInfo;
    }

    public JsonAutoDetect.Value getVisibility() {
        return this._visibility;
    }

    public Boolean getMergeable() {
        return this._mergeable;
    }

    /* renamed from: com.fasterxml.jackson.databind.cfg.b$a */
    /* loaded from: classes3.dex */
    static final class C4866a extends AbstractC4865b {

        /* renamed from: a */
        static final C4866a f14527a = new C4866a();

        private C4866a() {
        }
    }
}
