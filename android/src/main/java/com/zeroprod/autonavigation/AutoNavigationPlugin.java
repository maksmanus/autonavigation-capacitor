package com.zeroprod.autonavigation;

import android.app.Activity;
import android.webkit.WebView;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "AutoNavigation")
public class AutoNavigationPlugin extends Plugin {

    private AutoNavigation implementation = new AutoNavigation();

    private WebView webView;

    public Activity GetActivity()
    {
        return (Activity) this.bridge.getActivity();
    }
    AutoNavigationPlugin(PluginCall call)
    {
        webView = this.getBridge().getWebView();

        Activity baseActivity = this.GetActivity();
        baseActivity.getWindow().getDecorView().setFitsSystemWindows(true);
        baseActivity.getWindow().setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE |
                android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_UNCHANGED);
        webView.setFitsSystemWindows(true);
        call.resolve();
    }
}
