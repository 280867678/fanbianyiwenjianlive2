package me.listenzz.modal;

import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.modal.ReactModalHostView;

@ReactModule(name = TranslucentModalHostManager.REACT_CLASS)
public class TranslucentModalHostManager extends ReactModalHostManager {
    protected static final String REACT_CLASS = "TranslucentModalHostView";

    @Override // com.facebook.react.bridge.NativeModule, com.facebook.react.uimanager.ViewManager, com.facebook.react.views.modal.ReactModalHostManager
    public String getName() {
        return REACT_CLASS;
    }

    /* access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.views.modal.ReactModalHostManager, com.facebook.react.views.modal.ReactModalHostManager
    public ReactModalHostView createViewInstance(ThemedReactContext themedReactContext) {
        return new TranslucentModalHostView(themedReactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.views.modal.ReactModalHostManager, com.facebook.react.views.modal.ReactModalHostManager
    public LayoutShadowNode createShadowNodeInstance() {
        return new TranslucentModalHostShadowNode();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.views.modal.ReactModalHostManager
    public Class<? extends LayoutShadowNode> getShadowNodeClass() {
        return TranslucentModalHostShadowNode.class;
    }
}
