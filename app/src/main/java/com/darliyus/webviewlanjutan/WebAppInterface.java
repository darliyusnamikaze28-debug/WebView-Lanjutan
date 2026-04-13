package com.darliyus.webviewlanjutan;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

public class WebAppInterface {

    private Activity _activity;
    private Context _context;

    public WebAppInterface(Context context, Activity activity)
    {
        _context = context;
        _activity = activity;
    }

    @JavascriptInterface
    public void showToast(String message)
    {
        Toast.makeText(_context, message, Toast.LENGTH_LONG).show();
    }

    @JavascriptInterface
    public void showSms()
    {
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_APP_MESSAGING);
        _context.startActivity(intent);
    }


//    @JavascriptInterface
//    public void showWhatsApp(String mobileNumber, String message) {
//        // URL lama - membuka browser/WA Web
//        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(
//                "https://wa.me/" + mobileNumber.replace("+", "") + "?text=" + Uri.encode(message)
//        ));
//        _context.startActivity(intent);
//    }

    @JavascriptInterface
    public void showWhatsApp(String mobileNumber, String message) {
        // Gunakan URI scheme whatsapp:// agar langsung buka aplikasi
        Uri uri = Uri.parse("whatsapp://send?phone=" + mobileNumber.replace("+", "") + "&text=" + Uri.encode(message));
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        intent.setPackage("com.whatsapp"); // Paksa buka app WhatsApp

        // Cek apakah WhatsApp terinstall
        if (intent.resolveActivity(_context.getPackageManager()) != null) {
            _context.startActivity(intent);
        } else {
            // Fallback: buka Play Store jika WhatsApp tidak ada
            Intent fallback = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.whatsapp"));
            _context.startActivity(fallback);
        }
    }

    // ✅ Tambahkan method ini
    @JavascriptInterface
    public void scanQR() {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("googleapp://lens"));
        intent.setPackage("com.google.android.googlequicksearchbox");
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        if (intent.resolveActivity(_context.getPackageManager()) != null) {
            _context.startActivity(intent);
        } else {
            // Fallback: buka Play Store jika Google tidak ada
            Intent fallback = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.googlequicksearchbox"));
            fallback.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            _context.startActivity(fallback);
        }
    }
}