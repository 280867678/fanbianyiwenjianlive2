package com.taobao.gcanvas.bridges.p105rn.bridge;

import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackDataFactory;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap;

/* renamed from: com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackDataFactory */
public class WAEJSCallbackDataFactory implements IJSCallbackDataFactory {
    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackDataFactory
    public IJSCallbackMap createJSCallbackMap() {
        return new WAEJSCallbackMap();
    }
}
