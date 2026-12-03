package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Receiver screen. Displays the extras sent by MainActivity and hands the venue
 * to a map app with an implicit Intent.
 *
 * Work through TODO 8 to TODO 11 in order.
 */
public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // TODO 8: read the three extras from the Intent that started this screen.
        // The seats default is -1 (not 0) because 0 is a valid seat count;
        // -1 can only mean "the extra was missing".
        Intent received = getIntent();
        String title = received.getStringExtra(IntentKeys.TITLE);
        int seats = received.getIntExtra(IntentKeys.SEATS, -1);
        String venue = received.getStringExtra(IntentKeys.VENUE);

        // TODO 9: show each value, or a fallback when it is missing.
        TextView eventTitle = findViewById(R.id.eventTitle);
        TextView seatCount = findViewById(R.id.seatCount);
        TextView venueText = findViewById(R.id.venueText);

        boolean hasVenue = venue != null && !venue.trim().isEmpty();

        if (title != null && !title.trim().isEmpty()) {
            eventTitle.setText(title);
        } else {
            eventTitle.setText("Untitled event");
        }

        if (seats >= 0) {
            seatCount.setText("Seats: " + seats);
        } else {
            seatCount.setText("Seats unavailable");
        }

        if (hasVenue) {
            venueText.setText(venue);
        } else {
            venueText.setText("Venue unavailable");
        }

        // TODO 10: enable the map button only when there is a usable venue.
        Button openMap = findViewById(R.id.openMap);
        openMap.setEnabled(hasVenue);

        // TODO 11: implicit Intent to a map app; stay on this screen if none can handle it.
        openMap.setOnClickListener(v -> {
            Uri location = Uri.parse("geo:0,0?q=" + Uri.encode(venue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No map app available.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

