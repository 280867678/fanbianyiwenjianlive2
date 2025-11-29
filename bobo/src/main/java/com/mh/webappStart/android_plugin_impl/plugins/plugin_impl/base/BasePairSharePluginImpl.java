package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base;

public abstract class BasePairSharePluginImpl extends BasePluginImpl {
    protected boolean isOn = false;

    public BasePairSharePluginImpl() {
    }

    public BasePairSharePluginImpl(boolean z) {
        this.isOn = z;
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void setOn(boolean z) {
        this.isOn = z;
    }
}
