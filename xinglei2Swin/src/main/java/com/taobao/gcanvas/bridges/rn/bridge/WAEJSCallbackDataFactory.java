package com.taobao.gcanvas.bridges.rn.bridge;

import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackDataFactory;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap;

public class WAEJSCallbackDataFactory implements IJSCallbackDataFactory {
    public IJSCallbackArray createJSCallbackArray() {
        return new WAEJSCallbackArray();
    }

    public IJSCallbackMap createJSCallbackMap() {
        return new WAEJSCallbackMap();
    }
}
