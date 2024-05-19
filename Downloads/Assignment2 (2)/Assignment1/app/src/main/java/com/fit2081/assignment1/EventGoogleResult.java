package com.fit2081.assignment1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class EventGoogleResult extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_google_result);

        // using the ID set in previous step, get reference to the WebView
        WebView webView = findViewById(R.id.webView);

// get country name from Intent
        String countryName = getIntent().getExtras().getString("countryName");


// compile the Wikipedia URL, which will be used to load into WebView
        String wikiPageURL = "https://en.wikipedia.org/wiki/" + countryName;

// set new WebView Client for the WebView
// This gives the WebView ability to be load the URL in the current WebView
// instead of navigating to default web browser of the device
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(wikiPageURL);
    }
}