package m.co.rh.id.a_personal_stuff.base.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;

import androidx.core.content.FileProvider;

import java.io.File;

import m.co.rh.id.a_personal_stuff.base.constants.Constants;

public class UiUtils {
    // Hosts of the Open* Facts sibling databases. Product-page links are
    // opened in the browser via ACTION_VIEW — the app itself does no
    // networking (keeps its zero-permission identity).
    public static final String HOST_OPEN_FOOD_FACTS = "world.openfoodfacts.org";
    public static final String HOST_OPEN_BEAUTY_FACTS = "world.openbeautyfacts.org";
    public static final String HOST_OPEN_PRODUCTS_FACTS = "world.openproductsfacts.org";
    public static final String HOST_OPEN_PET_FOOD_FACTS = "world.openpetfoodfacts.org";

    public static void shareFile(Context context, File file, String chooserMessage) {
        shareFile(context, file, chooserMessage, "*/*");
    }

    public static void shareFile(Context context, File file, String chooserMessage, String mime) {
        Uri fileUri =
                FileProvider.getUriForFile(
                        context,
                        Constants.FILE_PROVIDER_AUTHORITY,
                        file);
        Intent shareIntent = new Intent();
        shareIntent.setAction(Intent.ACTION_SEND);
        shareIntent.putExtra(Intent.EXTRA_STREAM, fileUri);
        shareIntent.setType(mime);
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        shareIntent = Intent.createChooser(shareIntent, chooserMessage);
        shareIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(shareIntent);
    }

    /**
     * Builds the Open Food Facts product page URL for the given barcode.
     * Returns null when the barcode is null/blank (nothing to open).
     * The barcode is trimmed and URI-encoded before being appended.
     */
    public static String buildOpenFoodFactsUrl(String barcode) {
        return buildOpenFactsUrl(HOST_OPEN_FOOD_FACTS, barcode);
    }

    /**
     * Builds the product page URL for the given barcode on the Open* Facts
     * sibling database running on the given host (Open Food / Beauty /
     * Products / Pet Food Facts).
     * Returns null when the barcode is null/blank (nothing to open).
     * The barcode is trimmed and URI-encoded before being appended.
     */
    public static String buildOpenFactsUrl(String host, String barcode) {
        if (barcode == null) {
            return null;
        }
        String trimmedBarcode = barcode.trim();
        if (trimmedBarcode.isEmpty()) {
            return null;
        }
        return "https://" + host + "/product/" + Uri.encode(trimmedBarcode);
    }

    public static Activity getActivity(View view) {
        Context context = view.getContext();
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int getColorFromAttribute(Context context, int attribute) {
        Resources.Theme theme = context.getTheme();
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(attribute, typedValue, true);
        return typedValue.data;
    }

    private UiUtils() {
    }
}
