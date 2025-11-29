package com.facebook.drawee.controller;

import com.facebook.imagepipeline.systrace.FrescoSystrace;

class AbstractDraweeController$InternalForwardingListener<INFO> extends ForwardingControllerListener<INFO> {
    private AbstractDraweeController$InternalForwardingListener() {
    }

    public static <INFO> AbstractDraweeController$InternalForwardingListener<INFO> createInternal(ControllerListener<? super INFO> controllerListener, ControllerListener<? super INFO> controllerListener2) {
        if (FrescoSystrace.isTracing()) {
            FrescoSystrace.beginSection("AbstractDraweeController#createInternal");
        }
        ForwardingControllerListener abstractDraweeController$InternalForwardingListener = new AbstractDraweeController$InternalForwardingListener();
        abstractDraweeController$InternalForwardingListener.addListener(controllerListener);
        abstractDraweeController$InternalForwardingListener.addListener(controllerListener2);
        if (FrescoSystrace.isTracing() != null) {
            FrescoSystrace.endSection();
        }
        return abstractDraweeController$InternalForwardingListener;
    }
}
